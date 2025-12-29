import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DemographicsV1 {

    private List<Id> ids;
    private List<Id> historicalIds;
    private Name name;
    private List<Name> nameList;
    private String gender;
    private String birthDate;
    private Boolean deceasedBoolean;
    private List<Telecom> telecom;
    private List<Address> address;
    private String preferredLanguage;
    private String preferredLanguageTitle;

    // Getters and Setters
    public List<Id> getIds() { return ids; }
    public void setIds(List<Id> ids) { this.ids = ids; }

    public List<Id> getHistoricalIds() { return historicalIds; }
    public void setHistoricalIds(List<Id> historicalIds) { this.historicalIds = historicalIds; }

    public Name getName() { return name; }
    public void setName(Name name) { this.name = name; }

    public List<Name> getNameList() { return nameList; }
    public void setNameList(List<Name> nameList) { this.nameList = nameList; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public Boolean getDeceasedBoolean() { return deceasedBoolean; }
    public void setDeceasedBoolean(Boolean deceasedBoolean) { this.deceasedBoolean = deceasedBoolean; }

    public List<Telecom> getTelecom() { return telecom; }
    public void setTelecom(List<Telecom> telecom) { this.telecom = telecom; }

    public List<Address> getAddress() { return address; }
    public void setAddress(List<Address> address) { this.address = address; }

    public String getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(String preferredLanguage) { this.preferredLanguage = preferredLanguage; }

    public String getPreferredLanguageTitle() { return preferredLanguageTitle; }
    public void setPreferredLanguageTitle(String preferredLanguageTitle) { this.preferredLanguageTitle = preferredLanguageTitle; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Id {
        private String id;
        private String type;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Name {
        private String use;
        private String text;
        private List<String> prefix;
        private List<String> given;
        private List<String> family;
        private List<String> suffix;

        public String getUse() { return use; }
        public void setUse(String use) { this.use = use; }

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }

        public List<String> getPrefix() { return prefix; }
        public void setPrefix(List<String> prefix) { this.prefix = prefix; }

        public List<String> getGiven() { return given; }
        public void setGiven(List<String> given) { this.given = given; }

        public List<String> getFamily() { return family; }
        public void setFamily(List<String> family) { this.family = family; }

        public List<String> getSuffix() { return suffix; }
        public void setSuffix(List<String> suffix) { this.suffix = suffix; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Telecom {
        private String system;
        private String value;
        private String use;
        private Integer rank;

        public String getSystem() { return system; }
        public void setSystem(String system) { this.system = system; }

        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }

        public String getUse() { return use; }
        public void setUse(String use) { this.use = use; }

        public Integer getRank() { return rank; }
        public void setRank(Integer rank) { this.rank = rank; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Address {
        private String text;
        private List<String> line;
        private String city;
        private String district;
        private String state;
        private String postalCode;
        private String country;

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }

        public List<String> getLine() { return line; }
        public void setLine(List<String> line) { this.line = line; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getDistrict() { return district; }
        public void setDistrict(String district) { this.district = district; }

        public String getState() { return state; }
        public void setState(String state) { this.state = state; }

        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }
}
