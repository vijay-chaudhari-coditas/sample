import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AppointmentOrderV2 {

    private String messageType;
    private String triggerEvent;
    private String appointmentId;
    private String cancelReason;
    private Integer appointmentDuration;
    private String appointmentDurationUnit;
    private String appointmentStartDateTime;
    private String schedulingStatusId;
    private String schedulingStatusText;
    private List<Note> notes;
    private List<PatientId> patientIdList;
    private String patientDeathIndicator;
    private List<Provider> primaryCareProvider;
    private String handicap;
    private String patientClass;
    private AssignedPatientLocation assignedPatientLocation;
    private List<Provider> attendingProvider;
    private List<Provider> referringProvider;
    private List<Provider> consultingProvider;
    private String hospitalService;
    private List<Provider> admittingProvider;
    private String patientType;
    private VisitId visitId;
    private String dischargeDisposition;
    private String admitDateTime;
    private String dischargeDateTime;
    private String alternateVisitId;
    private List<AppointmentInformation> appointmentInformation;

    // Getters and Setters
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }

    public String getTriggerEvent() { return triggerEvent; }
    public void setTriggerEvent(String triggerEvent) { this.triggerEvent = triggerEvent; }

    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public String getCancelReason() { return cancelReason; }
    public void setCancelReason(String cancelReason) { this.cancelReason = cancelReason; }

    public Integer getAppointmentDuration() { return appointmentDuration; }
    public void setAppointmentDuration(Integer appointmentDuration) { this.appointmentDuration = appointmentDuration; }

    public String getAppointmentDurationUnit() { return appointmentDurationUnit; }
    public void setAppointmentDurationUnit(String appointmentDurationUnit) { this.appointmentDurationUnit = appointmentDurationUnit; }

    public String getAppointmentStartDateTime() { return appointmentStartDateTime; }
    public void setAppointmentStartDateTime(String appointmentStartDateTime) { this.appointmentStartDateTime = appointmentStartDateTime; }

    public String getSchedulingStatusId() { return schedulingStatusId; }
    public void setSchedulingStatusId(String schedulingStatusId) { this.schedulingStatusId = schedulingStatusId; }

    public String getSchedulingStatusText() { return schedulingStatusText; }
    public void setSchedulingStatusText(String schedulingStatusText) { this.schedulingStatusText = schedulingStatusText; }

    public List<Note> getNotes() { return notes; }
    public void setNotes(List<Note> notes) { this.notes = notes; }

    public List<PatientId> getPatientIdList() { return patientIdList; }
    public void setPatientIdList(List<PatientId> patientIdList) { this.patientIdList = patientIdList; }

    public String getPatientDeathIndicator() { return patientDeathIndicator; }
    public void setPatientDeathIndicator(String patientDeathIndicator) { this.patientDeathIndicator = patientDeathIndicator; }

    public List<Provider> getPrimaryCareProvider() { return primaryCareProvider; }
    public void setPrimaryCareProvider(List<Provider> primaryCareProvider) { this.primaryCareProvider = primaryCareProvider; }

    public String getHandicap() { return handicap; }
    public void setHandicap(String handicap) { this.handicap = handicap; }

    public String getPatientClass() { return patientClass; }
    public void setPatientClass(String patientClass) { this.patientClass = patientClass; }

    public AssignedPatientLocation getAssignedPatientLocation() { return assignedPatientLocation; }
    public void setAssignedPatientLocation(AssignedPatientLocation assignedPatientLocation) { this.assignedPatientLocation = assignedPatientLocation; }

    public List<Provider> getAttendingProvider() { return attendingProvider; }
    public void setAttendingProvider(List<Provider> attendingProvider) { this.attendingProvider = attendingProvider; }

    public List<Provider> getReferringProvider() { return referringProvider; }
    public void setReferringProvider(List<Provider> referringProvider) { this.referringProvider = referringProvider; }

    public List<Provider> getConsultingProvider() { return consultingProvider; }
    public void setConsultingProvider(List<Provider> consultingProvider) { this.consultingProvider = consultingProvider; }

    public String getHospitalService() { return hospitalService; }
    public void setHospitalService(String hospitalService) { this.hospitalService = hospitalService; }

    public List<Provider> getAdmittingProvider() { return admittingProvider; }
    public void setAdmittingProvider(List<Provider> admittingProvider) { this.admittingProvider = admittingProvider; }

    public String getPatientType() { return patientType; }
    public void setPatientType(String patientType) { this.patientType = patientType; }

    public VisitId getVisitId() { return visitId; }
    public void setVisitId(VisitId visitId) { this.visitId = visitId; }

    public String getDischargeDisposition() { return dischargeDisposition; }
    public void setDischargeDisposition(String dischargeDisposition) { this.dischargeDisposition = dischargeDisposition; }

    public String getAdmitDateTime() { return admitDateTime; }
    public void setAdmitDateTime(String admitDateTime) { this.admitDateTime = admitDateTime; }

    public String getDischargeDateTime() { return dischargeDateTime; }
    public void setDischargeDateTime(String dischargeDateTime) { this.dischargeDateTime = dischargeDateTime; }

    public String getAlternateVisitId() { return alternateVisitId; }
    public void setAlternateVisitId(String alternateVisitId) { this.alternateVisitId = alternateVisitId; }

    public List<AppointmentInformation> getAppointmentInformation() { return appointmentInformation; }
    public void setAppointmentInformation(List<AppointmentInformation> appointmentInformation) { this.appointmentInformation = appointmentInformation; }

    // Nested Classes
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Note {
        private String setId;
        private String sourceOfComment;
        private List<String> comments;

        public String getSetId() { return setId; }
        public void setSetId(String setId) { this.setId = setId; }

        public String getSourceOfComment() { return sourceOfComment; }
        public void setSourceOfComment(String sourceOfComment) { this.sourceOfComment = sourceOfComment; }

        public List<String> getComments() { return comments; }
        public void setComments(List<String> comments) { this.comments = comments; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PatientId {
        private String id;
        private String type;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Provider {
        private String idNumber;
        private String familyName;
        private String givenName;
        private String identifierTypeCode;

        public String getIdNumber() { return idNumber; }
        public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

        public String getFamilyName() { return familyName; }
        public void setFamilyName(String familyName) { this.familyName = familyName; }

        public String getGivenName() { return givenName; }
        public void setGivenName(String givenName) { this.givenName = givenName; }

        public String getIdentifierTypeCode() { return identifierTypeCode; }
        public void setIdentifierTypeCode(String identifierTypeCode) { this.identifierTypeCode = identifierTypeCode; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AssignedPatientLocation {
        private Facility facility;
        private Building building;
        private Department department;

        public Facility getFacility() { return facility; }
        public void setFacility(Facility facility) { this.facility = facility; }

        public Building getBuilding() { return building; }
        public void setBuilding(Building building) { this.building = building; }

        public Department getDepartment() { return department; }
        public void setDepartment(Department department) { this.department = department; }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Facility {
            private String namespaceId;
            private String universalId;
            private String universalIdType;

            public String getNamespaceId() { return namespaceId; }
            public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

            public String getUniversalId() { return universalId; }
            public void setUniversalId(String universalId) { this.universalId = universalId; }

            public String getUniversalIdType() { return universalIdType; }
            public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Building {
            private String namespaceId;
            private String universalId;
            private String universalIdType;

            public String getNamespaceId() { return namespaceId; }
            public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

            public String getUniversalId() { return universalId; }
            public void setUniversalId(String universalId) { this.universalId = universalId; }

            public String getUniversalIdType() { return universalIdType; }
            public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Department {
            private String namespaceId;
            private String universalId;
            private String universalIdType;

            public String getNamespaceId() { return namespaceId; }
            public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

            public String getUniversalId() { return universalId; }
            public void setUniversalId(String universalId) { this.universalId = universalId; }

            public String getUniversalIdType() { return universalIdType; }
            public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class VisitId {
        private String id;
        private String type;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AppointmentInformation {
        private String departmentId;
        private String departmentName;
        private AppointmentLocation appointmentLocation;
        private List<PersonnelProvider> personnelProvider;
        private List<Service> services;

        public String getDepartmentId() { return departmentId; }
        public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

        public String getDepartmentName() { return departmentName; }
        public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

        public AppointmentLocation getAppointmentLocation() { return appointmentLocation; }
        public void setAppointmentLocation(AppointmentLocation appointmentLocation) { this.appointmentLocation = appointmentLocation; }

        public List<PersonnelProvider> getPersonnelProvider() { return personnelProvider; }
        public void setPersonnelProvider(List<PersonnelProvider> personnelProvider) { this.personnelProvider = personnelProvider; }

        public List<Service> getServices() { return services; }
        public void setServices(List<Service> services) { this.services = services; }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class AppointmentLocation {
            private Facility facility;
            private Building building;
            private Department department;

            public Facility getFacility() { return facility; }
            public void setFacility(Facility facility) { this.facility = facility; }

            public Building getBuilding() { return building; }
            public void setBuilding(Building building) { this.building = building; }

            public Department getDepartment() { return department; }
            public void setDepartment(Department department) { this.department = department; }

            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class Facility {
                private String namespaceId;
                private String universalId;
                private String universalIdType;

                public String getNamespaceId() { return namespaceId; }
                public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

                public String getUniversalId() { return universalId; }
                public void setUniversalId(String universalId) { this.universalId = universalId; }

                public String getUniversalIdType() { return universalIdType; }
                public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
            }

            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class Building {
                private String namespaceId;
                private String universalId;
                private String universalIdType;

                public String getNamespaceId() { return namespaceId; }
                public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

                public String getUniversalId() { return universalId; }
                public void setUniversalId(String universalId) { this.universalId = universalId; }

                public String getUniversalIdType() { return universalIdType; }
                public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
            }

            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class Department {
                private String namespaceId;
                private String universalId;
                private String universalIdType;

                public String getNamespaceId() { return namespaceId; }
                public void setNamespaceId(String namespaceId) { this.namespaceId = namespaceId; }

                public String getUniversalId() { return universalId; }
                public void setUniversalId(String universalId) { this.universalId = universalId; }

                public String getUniversalIdType() { return universalIdType; }
                public void setUniversalIdType(String universalIdType) { this.universalIdType = universalIdType; }
            }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class PersonnelProvider {
            private ResourceRole resourceRole;
            private List<Provider> providers;

            public ResourceRole getResourceRole() { return resourceRole; }
            public void setResourceRole(ResourceRole resourceRole) { this.resourceRole = resourceRole; }

            public List<Provider> getProviders() { return providers; }
            public void setProviders(List<Provider> providers) { this.providers = providers; }

            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class ResourceRole {
                private String identifier;
                private String text;

                public String getIdentifier() { return identifier; }
                public void setIdentifier(String identifier) { this.identifier = identifier; }

                public String getText() { return text; }
                public void setText(String text) { this.text = text; }
            }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Service {
            private String startDateTime;
            private List<ServiceDetail> service;

            public String getStartDateTime() { return startDateTime; }
            public void setStartDateTime(String startDateTime) { this.startDateTime = startDateTime; }

            public List<ServiceDetail> getService() { return service; }
            public void setService(List<ServiceDetail> service) { this.service = service; }

            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class ServiceDetail {
                private String universalServiceIdentifierId;
                private String universalServiceIdentifierText;

                public String getUniversalServiceIdentifierId() { return universalServiceIdentifierId; }
                public void setUniversalServiceIdentifierId(String universalServiceIdentifierId) { this.universalServiceIdentifierId = universalServiceIdentifierId; }

                public String getUniversalServiceIdentifierText() { return universalServiceIdentifierText; }
                public void setUniversalServiceIdentifierText(String universalServiceIdentifierText) { this.universalServiceIdentifierText = universalServiceIdentifierText; }
            }
        }
    }
}
