import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PatientInfoDTO {

    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String sex;
    private String cellPhone;
    private String homePhone;
    private String email;
    private String mrn;
    private String address;
    private String address2;
    private String city;
    private String state;
    private String zip;
    private String appointmentDate;
    private String appointmentTime;
    private String accountProviderName;
    private String referringProvider;
    private String referringProviderFax;
    private String country;
    private String site;
    private String source;
    private String externalAppointmentId;
    private String appointmentReason;
    private String patientAccountNumber;
    private String secondaryPatientAccountNumber;

    // Getters and Setters

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }

    public String getHomePhone() {
        return homePhone;
    }

    public void setHomePhone(String homePhone) {
        this.homePhone = homePhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMrn() {
        return mrn;
    }

    public void setMrn(String mrn) {
        this.mrn = mrn;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getAccountProviderName() {
        return accountProviderName;
    }

    public void setAccountProviderName(String accountProviderName) {
        this.accountProviderName = accountProviderName;
    }

    public String getReferringProvider() {
        return referringProvider;
    }

    public void setReferringProvider(String referringProvider) {
        this.referringProvider = referringProvider;
    }

    public String getReferringProviderFax() {
        return referringProviderFax;
    }

    public void setReferringProviderFax(String referringProviderFax) {
        this.referringProviderFax = referringProviderFax;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getExternalAppointmentId() {
        return externalAppointmentId;
    }

    public void setExternalAppointmentId(String externalAppointmentId) {
        this.externalAppointmentId = externalAppointmentId;
    }

    public String getAppointmentReason() {
        return appointmentReason;
    }

    public void setAppointmentReason(String appointmentReason) {
        this.appointmentReason = appointmentReason;
    }

    public String getPatientAccountNumber() {
        return patientAccountNumber;
    }

    public void setPatientAccountNumber(String patientAccountNumber) {
        this.patientAccountNumber = patientAccountNumber;
    }

    public String getSecondaryPatientAccountNumber() {
        return secondaryPatientAccountNumber;
    }

    public void setSecondaryPatientAccountNumber(String secondaryPatientAccountNumber) {
        this.secondaryPatientAccountNumber = secondaryPatientAccountNumber;
    }
}
