

package com.sms.model;

public class Student {

    private int stdId;
    private String stdName;
    private String stdEmail;
    private String stdMobile;
    private String stdAddress;
    private String stdCourse;

    public Student() {
    }

    public Student(int stdId, String stdName, String stdEmail,
            String stdMobile, String stdAddress, String stdCourse) {

        this.stdId = stdId;
        this.stdName = stdName;
        this.stdEmail = stdEmail;
        this.stdMobile = stdMobile;
        this.stdAddress = stdAddress;
        this.stdCourse = stdCourse;
    }

    public int getStdId() {
        return stdId;
    }

    public void setStdId(int stdId) {
        this.stdId = stdId;
    }

    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    public String getStdEmail() {
        return stdEmail;
    }

    public void setStdEmail(String stdEmail) {
        this.stdEmail = stdEmail;
    }

    public String getStdMobile() {
        return stdMobile;
    }

    public void setStdMobile(String stdMobile) {
        this.stdMobile = stdMobile;
    }

    public String getStdAddress() {
        return stdAddress;
    }

    public void setStdAddress(String stdAddress) {
        this.stdAddress = stdAddress;
    }

    public String getStdCourse() {
        return stdCourse;
    }

    public void setStdCourse(String stdCourse) {
        this.stdCourse = stdCourse;
    }
}