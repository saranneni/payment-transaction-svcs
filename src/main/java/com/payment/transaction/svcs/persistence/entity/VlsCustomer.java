package com.payment.transaction.svcs.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "vls_customer")
@Getter
@Setter
public class VlsCustomer {

    @Id
    @Column(name = "customer_id", length = 50, nullable = false)
    private String customerId;

    @Column(name = "customer_type", length = 20, nullable = false)
    private String customerType;

    @Column(name = "first_name", length = 100, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 100, nullable = false)
    private String lastName;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "country_of_residence", length = 50)
    private String countryOfResidence;

    @Column(name = "nationality", length = 50)
    private String nationality;

    @Column(name = "kyc_status", length = 20, nullable = false)
    private String kycStatus;

    @Column(name = "risk_rating", length = 20)
    private String riskRating;

    @Column(name = "pep_flag")
    private Boolean pepFlag;

    @Column(name = "account_status", length = 20, nullable = false)
    private String accountStatus;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by", length = 50)
    private String createdBy;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    @Column(name = "address_line1", length = 200)
    private String addressLine1;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "postal_code", length = 20)
    private String postalCode;
}



