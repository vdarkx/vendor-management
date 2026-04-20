package com.vendor.entity;

import com.vendor.entity.enums.VendorStatus;
import com.vendor.entity.enums.VendorType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vendors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyName;

    @Column(unique = true, nullable = false)
    private String registrationNumber;

    @Column(unique = true, nullable = false)
    private String panNumber;

    @Column(unique = true, nullable = false)
    private String gstNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VendorType vendorType;

    private String category;
    private String address;
    private String phone;
    
    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VendorStatus status;

    @ToString.Exclude
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<VendorDocument> documents = new java.util.ArrayList<>();

    @ToString.Exclude
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<VendorOnboardingWorkflow> workflows = new java.util.ArrayList<>();

    @ToString.Exclude
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Contract> contracts = new java.util.ArrayList<>();

    @ToString.Exclude
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<VendorPerformanceLog> performanceLogs = new java.util.ArrayList<>();
}
