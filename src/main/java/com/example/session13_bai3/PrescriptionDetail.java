package com.example.session13_bai3;

@Entity
public class PrescriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    private String medicineName;
    private int quantity;

    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
    }
}
