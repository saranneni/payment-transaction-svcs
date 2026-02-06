package com.payment.transaction.svcs.service;

import com.payment.transaction.svcs.dto.ErrorMessageDTO;
import com.payment.transaction.svcs.dto.request.PaymentEventRequest;
import com.payment.transaction.svcs.dto.request.PaymentRequest;
import com.payment.transaction.svcs.dto.request.UpdateStatusRequest;
import com.payment.transaction.svcs.dto.response.PaymentResponse;
import com.payment.transaction.svcs.persistence.entity.Currency;
import com.payment.transaction.svcs.persistence.entity.Payment;
import com.payment.transaction.svcs.persistence.entity.PaymentEvent;
import com.payment.transaction.svcs.persistence.entity.PaymentStatusHistory;
import com.payment.transaction.svcs.persistence.entity.VlsCustomer;
import com.payment.transaction.svcs.persistence.mapper.PaymentMapper;
import com.payment.transaction.svcs.persistence.repo.CurrencyRepo;
import com.payment.transaction.svcs.persistence.repo.PaymentEventRepository;
import com.payment.transaction.svcs.persistence.repo.PaymentRepository;
import com.payment.transaction.svcs.persistence.repo.PaymentStatusHistoryRepository;
import com.payment.transaction.svcs.persistence.repo.VlsCustomerRepository;
import com.payment.transaction.svcs.util.Enums;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PaymentStatusHistoryRepository historyRepository;

    @Autowired
    private PaymentEventRepository eventRepository;

    @Autowired
    private PaymentMapper paymentMapper;

    @Autowired
    private CurrencyRepo currencyRepo;

    // ✅ NEW REPOSITORY
    @Autowired
    private VlsCustomerRepository vlsCustomerRepository;

    /**
     * CREATE PAYMENT
     */
    public PaymentResponse createPayment(PaymentRequest request) {

        List<ErrorMessageDTO> errorMessageDTO = new ArrayList<>();
        errorMessageDTO.addAll(validateCreatePaymentDetails(request));

        if (!errorMessageDTO.isEmpty()) {
            PaymentResponse paymentResponse = new PaymentResponse();
            paymentResponse.setErrorMessage(errorMessageDTO);
            return paymentResponse;
        }

        Payment payment = new Payment();
        payment.setPaymentReference(request.getPaymentReference());
        payment.setCustomerId(request.getCustomerId());
        payment.setAmount(request.getAmount());
        payment.setCurrency(request.getCurrency());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentRail(request.getPaymentRail());
        payment.setDescription(request.getDescription());
        payment.setStatus("CREATED");
        payment.setCreatedAt(LocalDateTime.now());
        payment.setUpdatedAt(LocalDateTime.now());

        Payment saved = paymentRepository.save(payment);
        return paymentMapper.mapToResponse(saved);
    }

    /**
     * UPDATE PAYMENT STATUS
     */
    public PaymentResponse updatePaymentStatus(UUID id, UpdateStatusRequest request) {

        Payment payment = getPayment(id);

        PaymentStatusHistory history = new PaymentStatusHistory();
        history.setPayment(payment);
        history.setOldStatus(payment.getStatus());
        history.setNewStatus(request.getNewStatus());
        history.setReasonCode(request.getReasonCode());
        history.setCreatedAt(LocalDateTime.now());
        history.setCreatedBy("SYSTEM");

        historyRepository.save(history);

        payment.setStatus(request.getNewStatus());
        payment.setUpdatedAt(LocalDateTime.now());

        paymentRepository.save(payment);

        return null;
    }

    /**
     * ADD PAYMENT EVENT
     */
    public void addPaymentEvent(UUID id, PaymentEventRequest request) {

        Payment payment = getPayment(id);

        PaymentEvent event = new PaymentEvent();
        event.setPayment(payment);
        event.setEventType(request.getEventType());
        event.setPayload(request.getPayload());
        event.setReceivedAt(LocalDateTime.now());

        eventRepository.save(event);
    }

    /**
     * HELPER — FETCH PAYMENT
     */
    private Payment getPayment(UUID id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    /**
     * VALIDATIONS
     */
    private List<ErrorMessageDTO> validateCreatePaymentDetails(PaymentRequest request) {

        List<ErrorMessageDTO> errorMessageDTO = new ArrayList<>();

        // Amount validation
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            errorMessageDTO.add(
                    setErrorMessage(
                            Enums.ENTITY_FIELDS.AMOUNT.msgTxt,
                            String.format(
                                    Enums.ERROR_MSG.AMOUNT_INVALID.msgTxt,
                                    request.getCustomerId(),
                                    request.getPaymentReference()
                            )
                    )
            );
        }

        duplicatePaymentReferenceCheck(request, errorMessageDTO);

        validateCustomerIdAndCurrency(request, errorMessageDTO);  // ✅ NEW

        return errorMessageDTO;
    }

    private void duplicatePaymentReferenceCheck(PaymentRequest request, List<ErrorMessageDTO> errorMessageDTOList) {

        Optional<Payment> payment = paymentRepository.findByPaymentReference(request.getPaymentReference());

        if (payment.isPresent()) {
            errorMessageDTOList.add(
                    setErrorMessage(
                            Enums.ENTITY_FIELDS.PAYMENT_REF.msgTxt,
                            String.format(Enums.ERROR_MSG.DUPLICATE_PAYMENT_REF.msgTxt, request.getPaymentReference())
                    )
            );
        }
    }



    // ✅ CUSTOMER ID VALIDATION
    private void validateCustomerIdAndCurrency(PaymentRequest paymentRequest, List<ErrorMessageDTO> errorList) {

        Optional<VlsCustomer> customer = vlsCustomerRepository.findByCustomerId(paymentRequest.getCustomerId());

        if (customer.isEmpty()) {
            errorList.add(
                    setErrorMessage(
                            Enums.ENTITY_FIELDS.CUSTOMER_ID.msgTxt,
                            String.format(
                                    Enums.ERROR_MSG.INVALID_CUSTOMER_ID.msgTxt, paymentRequest.getCustomerId()

                            )
                    )
            );
        }

        List<Currency> currencyList = currencyRepo.findByCurrencyCode(paymentRequest.getCurrency());


        if (currencyList.isEmpty()) {
            errorList.add(
                    setErrorMessage(
                            Enums.ENTITY_FIELDS.CURRENCY.msgTxt,
                            Enums.ERROR_MSG.INVALID_CURRENCY.msgTxt
                    )
            );
        }
    }

    private ErrorMessageDTO setErrorMessage(String fieldName, String msg) {
        ErrorMessageDTO errorMessageDTO = new ErrorMessageDTO();
        errorMessageDTO.setMessageCode(fieldName);
        errorMessageDTO.setMessageText(msg);
        return errorMessageDTO;
    }
}





