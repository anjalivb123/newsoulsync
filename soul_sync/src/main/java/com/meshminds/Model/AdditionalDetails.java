package com.meshminds.Model;

public class AdditionalDetails {

    //for additional details of the organization
    //both orphanage and old age home

    private String estYear;
    private String noOfResidents;
    private String orgDesc;
    private String orgMission;
    private String reviewerName;
    private String reviewMessage;

    public String getEstYear() {
        return estYear;
    }

    public void setEstYear(String estYear) {
        this.estYear = estYear;
    }

    public String getNoOfResidents() {
        return noOfResidents;
    }

    public void setNoOfResidents(String noOfResidents) {
        this.noOfResidents = noOfResidents;
    }

    public String getOrgDesc() {
        return orgDesc;
    }

    public void setOrgDesc(String orgDesc) {
        this.orgDesc = orgDesc;
    }

    public String getOrgMission() {
        return orgMission;
    }

    public void setOrgMission(String orgMission) {
        this.orgMission = orgMission;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public String getReviewMessage() {
        return reviewMessage;
    }

    public void setReviewMessage(String reviewMessage) {
        this.reviewMessage = reviewMessage;
    }

}
