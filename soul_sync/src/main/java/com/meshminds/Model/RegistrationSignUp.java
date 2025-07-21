package com.meshminds.Model;
import java.time.LocalDate; // For DatePicker value
public class RegistrationSignUp {




    // --- Basic Information ---
    private String organizationType; // From ComboBox: "Orphanage", "Old Age Home"
    private String organizationName; // From TextField
    private String founderName;      // From TextField
    private String ownerType;        // From ComboBox: "Private Ownership", "NGOs and Charitable Trusts", "Government-run"
    private String contactEmail;     // From TextField: "Enter Contact/Gmail"
    private int activeAdmissionsCount; // From TextField: "Enter Count of Active Admissions"
    private LocalDate establishmentDate; // From DatePicker: "Enter Date of Establishment"

    // --- Address Information ---
    private String streetVillageCity; // From TextField: "Enter street,village/city"
    private String district;          // From TextField: "Enter district"
    private String state;             // From TextField: "Enter state"

    // --- Registration/Certifications ---
    private boolean registeredWithNgoDarpan; 
    private String ngoDarpanId;              
    public String getOrganizationType() {
        return organizationType;
    }
    public void setOrganizationType(String organizationType) {
        this.organizationType = organizationType;
    }
    public String getOrganizationName() {
        return organizationName;
    }
    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }
    public String getFounderName() {
        return founderName;
    }
    public void setFounderName(String founderName) {
        this.founderName = founderName;
    }
    public String getOwnerType() {
        return ownerType;
    }
    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }
    public String getContactEmail() {
        return contactEmail;
    }
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
    public int getActiveAdmissionsCount() {
        return activeAdmissionsCount;
    }
    public void setActiveAdmissionsCount(int activeAdmissionsCount) {
        this.activeAdmissionsCount = activeAdmissionsCount;
    }
    public LocalDate getEstablishmentDate() {
        return establishmentDate;
    }
    public void setEstablishmentDate(LocalDate establishmentDate) {
        this.establishmentDate = establishmentDate;
    }
    public String getStreetVillageCity() {
        return streetVillageCity;
    }
    public void setStreetVillageCity(String streetVillageCity) {
        this.streetVillageCity = streetVillageCity;
    }
    public String getDistrict() {
        return district;
    }
    public void setDistrict(String district) {
        this.district = district;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
    public boolean isRegisteredWithNgoDarpan() {
        return registeredWithNgoDarpan;
    }
    public void setRegisteredWithNgoDarpan(boolean registeredWithNgoDarpan) {
        this.registeredWithNgoDarpan = registeredWithNgoDarpan;
    }
    public String getNgoDarpanId() {
        return ngoDarpanId;
    }
    public void setNgoDarpanId(String ngoDarpanId) {
        this.ngoDarpanId = ngoDarpanId;
    }
    // public String toString(){
    //     return "Organization[Oraganization="+organizationName+"]";
    // }

   


}