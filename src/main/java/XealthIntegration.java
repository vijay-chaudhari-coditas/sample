import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class XealthIntegration {

    private static String data = "{\n  \"patientIdentity\": {\n    \"ids\": [\n      {\n        \"id\": \"e987654\",\n        \"type\": \"enterprise\",\n        \"origin\": \"epic\"\n      },\n      {\n        \"id\": \"xealth-9f6e21bb-5140-4434-8277-44c0335fcf0e\",\n        \"origin\": \"xealth\",\n        \"type\": \"xealthPID\"\n      },\n      {\n        \"id\": \"10052608741\",\n        \"type\": \"mrn\",\n        \"origin\": \"epic\"\n      }\n    ],\n    \"historicalIds\": [\n      {\n        \"id\": \"E99999901\",\n        \"type\": \"enterprise\",\n        \"origin\": \"epic\"\n      }\n    ]\n  },\n  \"orderInfo\": {\n    \"deployment\": \"artificialhealthcare\",\n    \"orderId\": \"49aad97d-10ba-4ee5-b4a8-e5656f0e9a41\",\n    \"orderSource\": \"appointment\",\n    \"orderState\": \"ordered\",\n    \"partnerId\": \"awesome_partner\",\n    \"programId\": \"awesome_program_101\",\n    \"programTitle\": \"Glucose Monitoring\",\n    \"contentTag\": [\"diet\", \"glucose\", \"diabetes\"],\n    \"orderCreationDateTime\": \"2021-08-15T05:12:47.080Z\",\n    \"orderUpdateDateTime\": \"2021-08-15T05:12:47.080Z\",\n    \"orderDatasetsUpdateDateTime\": \"2021-08-15T05:12:47.080Z\"\n  },\n  \"datasets\": {\n    \"activeMedicationRequestsV1\": {\n      \"activeMedicationRequests\": [\n        {\n          \"identifier\": [\n            {\n              \"id\": \"1130066\",\n              \"type\": \"urn:oid:1.2.840.114350.1.13.0.1.7.2.798268\"\n            }\n          ],\n          \"status\": \"active\",\n          \"intent\": \"order\",\n          \"authoredOn\": \"2021-12-16\",\n          \"substitutionAllowedBoolean\": true,\n          \"category\": [\n            {\n              \"code\": [\n                {\n                  \"system\": \"http://terminology.hl7.org/CodeSystem/medicationrequest-category\",\n                  \"code\": \"community\",\n                  \"display\": \"Community\"\n                }\n              ],\n              \"text\": \"Community\"\n            }\n          ],\n          \"doNotPerformBoolean\": true,\n          \"priorPrescriptionBoolean\": true,\n          \"medication\": {\n            \"code\": [\n              {\n                \"system\": \"http://www.nlm.nih.gov/research/umls/rxnorm\",\n                \"code\": \"435\",\n                \"display\": \"Albuterol\"\n              }\n            ],\n            \"text\": \"albuterol\"\n          },\n          \"dosageInstruction\": [\n            {\n              \"asNeededBoolean\": true,\n              \"text\": \"Take 200 mg by mouth 1 (one) time each day., Starting Thu 12/16/2021, Normal\",\n              \"patientInstruction\": \"Take 200 mg by mouth 1 (one) time each day.\",\n              \"timing\": {\n                \"repeat\": {\n                  \"boundsPeriod\": {\n                    \"start\": \"2021-12-16\",\n                    \"end\": \"2021-12-23\"\n                  },\n                  \"timeOfDay\": [\"09:00:00\"]\n                },\n                \"code\": {\n                  \"text\": \"900\"\n                }\n              },\n              \"doseAndRate\": [\n                {\n                  \"type\": {\n                    \"code\": [{}],\n                    \"text\": \"ordered\"\n                  },\n                  \"doseQuantity\": {\n                    \"value\": 600,\n                    \"unit\": \"mg\",\n                    \"system\": \"http://unitsofmeasure.org\",\n                    \"code\": \"mg\"\n                  },\n                  \"doseRange\": {\n                    \"low\": {},\n                    \"high\": {}\n                  },\n                  \"rateQuantity\": {\n                    \"value\": 17.55,\n                    \"unit\": \"mL/hr\",\n                    \"system\": \"http://unitsofmeasure.org\",\n                    \"code\": \"mL/h\"\n                  }\n                }\n              ],\n              \"route\": {\n                \"code\": [\n                  {\n                    \"system\": \"http://snomed.info/sct\",\n                    \"code\": \"78421000\",\n                    \"display\": \"Intramuscular route (qualifier value)\"\n                  }\n                ],\n                \"text\": \"IM\"\n              }\n            }\n          ],\n          \"courseOfTherapyType\": {\n            \"code\": [\n              {\n                \"system\": \"http://snomed.info/sct\",\n                \"code\": \"78421000\",\n                \"display\": \"Intramuscular route (qualifier value)\"\n              }\n            ],\n            \"text\": \"IM\"\n          },\n          \"requester\": {\n            \"dataAbsentReason\": \"unknown\",\n            \"name\": [\n              {\n                \"use\": \"usual\",\n                \"text\": \"Sir FirstName LastName MD\",\n                \"prefix\": [\"Sir\"],\n                \"given\": [\"FirstName\"],\n                \"family\": \"LastName\",\n                \"suffix\": [\"MD\"]\n              }\n            ],\n            \"identifier\": [\n              {\n                \"type\": {\n                  \"text\": \"NPI\"\n                },\n                \"value\": \"4768294628\"\n              }\n            ]\n          },\n          \"reasonCode\": [\n            {\n              \"code\": [\n                {\n                  \"system\": \"http://hl7.org/fhir/sid/icd-10-cm\",\n                  \"code\": \"I10\",\n                  \"display\": \"Essential (primary) hypertension\"\n                }\n              ],\n              \"text\": \"Benign hypertension\"\n            }\n          ],\n          \"reported\": {\n            \"reportedBoolean\": true,\n            \"reporter\": {\n              \"name\": [\n                {\n                  \"use\": \"usual\",\n                  \"text\": \"Sir FirstName LastName MD\",\n                  \"prefix\": [\"Sir\"],\n                  \"given\": [\"FirstName\"],\n                  \"family\": \"LastName\",\n                  \"suffix\": [\"MD\"]\n                }\n              ],\n              \"identifier\": [\n                {\n                  \"type\": {\n                    \"text\": \"NPI\"\n                  },\n                  \"value\": \"4768294628\"\n                }\n              ]\n            }\n          },\n          \"visitId\": [\n            {\n              \"id\": \"3568\",\n              \"type\": \"urn:oid:1.2.840.114350.1.13.0.1.7.3.698084.8\"\n            }\n          ],\n          \"dispenseRequest\": {\n            \"validityPeriod\": {\n              \"start\": \"2022-10-27T00:00:00Z\",\n              \"end\": \"2022-10-30T00:00:00Z\"\n            },\n            \"quantity\": {\n              \"value\": 1,\n              \"unit\": \"EA\",\n              \"system\": \"http://unitsofmeasure.org\",\n              \"code\": \"{Each}\"\n            },\n            \"numberOfRepeatsAllowed\": 0,\n            \"expectedSupplyDuration\": {\n              \"value\": 4,\n              \"unit\": \"Day\",\n              \"system\": \"http://unitsofmeasure.org\",\n              \"code\": \"d\"\n            }\n          },\n          \"notes\": [\n            {\n              \"text\": \"This is a sample note\",\n              \"author\": {\n                \"name\": [\n                  {\n                    \"use\": \"usual\",\n                    \"text\": \"Sir FirstName LastName MD\",\n                    \"prefix\": [\"Sir\"],\n                    \"given\": [\"FirstName\"],\n                    \"family\": \"LastName\",\n                    \"suffix\": [\"MD\"]\n                  }\n                ],\n                \"identifier\": [\n                  {\n                    \"type\": {},\n                    \"value\": \"4768294628\"\n                  }\n                ]\n              },\n              \"time\": \"2023-07-06T15:37:10.000-05:00\"\n            }\n          ]\n        }\n      ]\n    },\n    \"coverageV1\": [\n      {\n        \"payor\": {\n          \"id\": [\"70022\"],\n          \"name\": [\"ANTHEM BC VIVITY HMO MC\"],\n          \"address\": [\n            {\n              \"text\": \"999 Fake Rd\\nOLYMPIA WA 98501\",\n              \"line\": [\"999 Fake Rd\"],\n              \"city\": \"OLYMPIA\",\n              \"district\": \"THURSTON\",\n              \"state\": \"Washington\",\n              \"postalCode\": \"98501\",\n              \"country\": \"United States of America\"\n            }\n          ]\n        },\n        \"plan\": {\n          \"id\": \"18027405\",\n          \"name\": \"ANTHEM BC VIVITY HMO MC\",\n          \"effectiveDate\": \"20210101\",\n          \"expirationDate\": \"20220101\",\n          \"type\": \"Self\"\n        },\n        \"group\": {\n          \"groupNumber\": \"1802033449\",\n          \"groupName\": [\"BC HNB050HWV-HU2-489T-VIVITY\"],\n          \"groupEmployerName\": \"SomeCompany\"\n        },\n        \"subscriber\": {\n          \"name\": [\n            {\n              \"familyName\": \"LastName\",\n              \"givenName\": \"FirstName\",\n              \"nameTypeCode\": \"1\"\n            }\n          ],\n          \"relationshipToPatient\": \"Self\",\n          \"id\": \"CAL123X9876520\",\n          \"dateOfBirth\": \"19800905\",\n          \"address\": [\n            {\n              \"text\": \"999 Fake Rd\\nOLYMPIA WA 98501\",\n              \"line\": [\"999 Fake Rd\"],\n              \"city\": \"OLYMPIA\",\n              \"district\": \"THURSTON\",\n              \"state\": \"Washington\",\n              \"postalCode\": \"98501\",\n              \"country\": \"United States of America\"\n            }\n          ]\n        },\n        \"insuredIndividual\": {\n          \"administrativeSex\": \"M\",\n          \"idNumber\": \"12345\",\n          \"employmentStatus\": \"Retired\"\n        },\n        \"filingOrder\": \"*1**1\",\n        \"companyPlanCode\": \"1382\",\n        \"verificationStatus\": \"12384\",\n        \"coverageType\": \"BOTH\"\n      }\n    ],\n    \"demographicsV1\": {\n      \"ids\": [\n        {\n          \"id\": \"e987654\",\n          \"type\": \"enterprise\"\n        },\n        {\n          \"id\": \"10052608741\",\n          \"type\": \"mrn\"\n        }\n      ],\n      \"historicalIds\": [\n        {\n          \"id\": \"E99999901\",\n          \"type\": \"enterprise\"\n        }\n      ],\n      \"name\": {\n        \"use\": \"usual\",\n        \"text\": \"Sir Senor FirstName First LastName Last MD,DDS\",\n        \"prefix\": [\"Sir\", \"Senor\"],\n        \"given\": [\"FirstName\", \"First\"],\n        \"family\": [\"LastName\", \"Last\"],\n        \"suffix\": [\"MD\", \"DDS\"]\n      },\n      \"nameList\": [\n        {\n          \"use\": \"usual\",\n          \"text\": \"Sir Senor FirstName First LastName Last MD,DDS\",\n          \"prefix\": [\"Sir\", \"Senor\"],\n          \"given\": [\"FirstName\", \"First\"],\n          \"family\": [\"LastName\", \"Last\"],\n          \"suffix\": [\"MD\", \"DDS\"]\n        },\n        {\n          \"use\": \"official\",\n          \"text\": \"Sir FirstName LastName MD,DDS\",\n          \"prefix\": [\"Sir\"],\n          \"given\": [\"FirstName\"],\n          \"family\": [\"LastName\"],\n          \"suffix\": [\"MD\", \"DDS\"]\n        }\n      ],\n      \"gender\": \"male\",\n      \"birthDate\": \"1974-11-28\",\n      \"deceasedBoolean\": false,\n      \"telecom\": [\n        {\n          \"system\": \"phone\",\n          \"value\": \"888-555-2222\",\n          \"use\": \"mobile\",\n          \"rank\": 1\n        },\n        {\n          \"system\": \"phone\",\n          \"value\": \"888-555-1212\",\n          \"use\": \"home\"\n        },\n        {\n          \"system\": \"email\",\n          \"value\": \"home@example.com\",\n          \"use\": \"home\",\n          \"rank\": 1\n        },\n        {\n          \"system\": \"email\",\n          \"value\": \"work@example.com\",\n          \"use\": \"work\"\n        }\n      ],\n      \"address\": [\n        {\n          \"text\": \"999 Fake Rd\\nOLYMPIA WA 98501\",\n          \"line\": [\"999 Fake Rd\", \"PO BOX 91818\"],\n          \"city\": \"OLYMPIA\",\n          \"district\": \"THURSTON\",\n          \"state\": \"Washington\",\n          \"postalCode\": \"98501\",\n          \"country\": \"United States of America\"\n        }\n      ],\n      \"preferredLanguage\": \"spa\",\n      \"preferredLanguageTitle\": \"Spanish\"\n    },\n    \"appointmentOrderV1\": {\n      \"messageType\": \"SIU\",\n      \"triggerEvent\": \"S12\",\n      \"fillerAppointmentId\": \"9876\",\n      \"cancelReason\": \"SCHEDULED\",\n      \"appointmentDuration\": 145,\n      \"appointmentDurationUnit\": \"MIN\",\n      \"appointmentStartDateTime\": \"2019-05-08T16:25:00Z\",\n      \"schedulingStatusId\": \"Sch\",\n      \"schedulingStatusText\": \"Scheduled\",\n      \"notes\": [\n        {\n          \"setId\": \"888\",\n          \"sourceOfComment\": \"EPIC\",\n          \"comments\": [\"comment1\", \"comment2\"]\n        }\n      ],\n      \"patientIdList\": [\n        {\n          \"id\": \"60000020000\",\n          \"type\": \"mrn\"\n        }\n      ],\n      \"patientAccountNumber\": \"70000999999\",\n      \"patientDeathIndicator\": \"N\",\n      \"primaryCareProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"handicap\": \"handicap\",\n      \"patientClass\": \"Hospital Amb\",\n      \"assignedPatientLocation\": {\n        \"namespaceId\": \"XH\",\n        \"universalId\": \"4659871456\",\n        \"universalIdType\": \"NPI\"\n      },\n      \"attendingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"referringProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"consultingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"hospitalService\": \"HOP\",\n      \"admittingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"patientType\": \"O\",\n      \"visitNumber\": \"5734628478\",\n      \"dischargeDisposition\": \"HOME\",\n      \"admitDateTime\": \"2019-10-02T21:40:17Z\",\n      \"dischargeDateTime\": \"2019-10-07T07:59:00Z\",\n      \"alternateVisitId\": \"1\",\n      \"appointmentInformation\": [\n        {\n          \"appointmentLocation\": {\n            \"resourceGroupId\": \"1000855006\",\n            \"resourceGroupName\": \"XH PRIMARY CARE\"\n          },\n          \"personnelProvider\": [\n            {\n              \"id\": \"100\",\n              \"text\": \"MD\",\n              \"providers\": [\n                {\n                  \"idNumber\": \"8888888888\",\n                  \"familyName\": \"Smith\",\n                  \"givenName\": \"John\",\n                  \"identifierTypeCode\": \"NPI\"\n                }\n              ]\n            }\n          ],\n          \"services\": [\n            {\n              \"dateTimeOfService\": \"2019-05-08T16:25:00Z\",\n              \"service\": [\n                {\n                  \"universalServiceIdentifierId\": \"1004\",\n                  \"universalServiceIdentifierText\": \"OFFICE VISIT\"\n                }\n              ]\n            }\n          ]\n        }\n      ]\n    },\n    \"appointmentOrderV2\": {\n      \"messageType\": \"SIU\",\n      \"triggerEvent\": \"S12\",\n      \"appointmentId\": \"9876\",\n      \"cancelReason\": \"SCHEDULED\",\n      \"appointmentDuration\": 145,\n      \"appointmentDurationUnit\": \"MIN\",\n      \"appointmentStartDateTime\": \"2019-05-08T16:25:00Z\",\n      \"schedulingStatusId\": \"Sch\",\n      \"schedulingStatusText\": \"Scheduled\",\n      \"notes\": [\n        {\n          \"setId\": \"888\",\n          \"sourceOfComment\": \"EPIC\",\n          \"comments\": [\"comment1\", \"comment2\"]\n        }\n      ],\n      \"patientIdList\": [\n        {\n          \"id\": \"60000020000\",\n          \"type\": \"mrn\"\n        }\n      ],\n      \"patientDeathIndicator\": \"N\",\n      \"primaryCareProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"handicap\": \"handicap\",\n      \"patientClass\": \"Hospital Amb\",\n      \"assignedPatientLocation\": {\n        \"facility\": {\n          \"namespaceId\": \"XH\",\n          \"universalId\": \"4659871456\",\n          \"universalIdType\": \"NPI\"\n        },\n        \"building\": {\n          \"namespaceId\": \"XH\",\n          \"universalId\": \"4659871456\",\n          \"universalIdType\": \"NPI\"\n        },\n        \"department\": {\n          \"namespaceId\": \"XH\",\n          \"universalId\": \"4659871456\",\n          \"universalIdType\": \"NPI\"\n        }\n      },\n      \"attendingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"referringProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"consultingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"hospitalService\": \"HOP\",\n      \"admittingProvider\": [\n        {\n          \"idNumber\": \"8888888888\",\n          \"familyName\": \"Smith\",\n          \"givenName\": \"John\",\n          \"identifierTypeCode\": \"NPI\"\n        }\n      ],\n      \"patientType\": \"O\",\n      \"visitId\": {\n        \"id\": \"60000020000\",\n        \"type\": \"mrn\"\n      },\n      \"dischargeDisposition\": \"HOME\",\n      \"admitDateTime\": \"2019-10-02T21:40:17Z\",\n      \"dischargeDateTime\": \"2019-10-07T07:59:00Z\",\n      \"alternateVisitId\": \"1\",\n      \"appointmentInformation\": [\n        {\n          \"departmentId\": \"1000855006\",\n          \"departmentName\": \"XH PRIMARY CARE\",\n          \"appointmentLocation\": {\n            \"facility\": {\n              \"namespaceId\": \"XH\",\n              \"universalId\": \"4659871456\",\n              \"universalIdType\": \"NPI\"\n            },\n            \"building\": {\n              \"namespaceId\": \"XH\",\n              \"universalId\": \"4659871456\",\n              \"universalIdType\": \"NPI\"\n            },\n            \"department\": {\n              \"namespaceId\": \"XH\",\n              \"universalId\": \"4659871456\",\n              \"universalIdType\": \"NPI\"\n            }\n          },\n          \"personnelProvider\": [\n            {\n              \"resourceRole\": {\n                \"identifier\": \"100\",\n                \"text\": \"MD\"\n              },\n              \"providers\": [\n                {\n                  \"idNumber\": \"8888888888\",\n                  \"familyName\": \"Smith\",\n                  \"givenName\": \"John\",\n                  \"identifierTypeCode\": \"NPI\"\n                }\n              ]\n            }\n          ],\n          \"services\": [\n            {\n              \"startDateTime\": \"2019-05-08T16:25:00Z\",\n              \"service\": [\n                {\n                  \"universalServiceIdentifierId\": \"1004\",\n                  \"universalServiceIdentifierText\": \"OFFICE VISIT\"\n                }\n              ]\n            }\n          ]\n        }\n      ]\n    },\n    \"patientCoveragesV1\": {\n      \"coverages\": [\n        {\n          \"subscriberId\": \"123456789\",\n          \"status\": \"active\",\n          \"order\": 1,\n          \"type\": {\n            \"coding\": [\n              {\n                \"code\": \"HMO\",\n                \"system\": \"http://terminology.hl7.org/CodeSystem/v3-ActCode\",\n                \"display\": \"Health Maintenance Organization\"\n              }\n            ],\n            \"text\": \"Health Maintenance Organization\"\n          },\n          \"identifier\": [\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"MB\",\n                    \"system\": \"http://terminology.hl7.org/CodeSystem/v2-0203\",\n                    \"display\": \"Member Number\"\n                  }\n                ]\n              },\n              \"value\": \"333\"\n            }\n          ],\n          \"period\": {\n            \"start\": \"2020-01-01\"\n          },\n          \"class\": [\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"plan\",\n                    \"system\": \"http://hl7.org/fhir/R4/valueset-coverage-class.html\",\n                    \"display\": \"Plan\"\n                  }\n                ]\n              },\n              \"name\": \"Plan Number\",\n              \"value\": \"111\"\n            },\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"group\",\n                    \"system\": \"http://hl7.org/fhir/R4/valueset-coverage-class.html\",\n                    \"display\": \"Group\"\n                  }\n                ]\n              },\n              \"name\": \"Group Number\",\n              \"value\": \"222\"\n            }\n          ],\n          \"relationship\": {\n            \"coding\": [\n              {\n                \"code\": \"self\",\n                \"system\": \"http://terminology.hl7.org/CodeSystem/subscriber-relationship\",\n                \"display\": \"Self\"\n              }\n            ],\n            \"text\": \"Self\"\n          },\n          \"payor\": [\n            {\n              \"active\": true,\n              \"name\": \"Acme Insurance\",\n              \"identifier\": [\n                {\n                  \"use\": \"official\",\n                  \"system\": \"http://open.epic.com/FHIR/StructureDefinition/payer-id\",\n                  \"value\": \"100\"\n                }\n              ],\n              \"address\": [\n                {\n                  \"line\": [\"123 Main St\"],\n                  \"city\": \"Anytown\",\n                  \"state\": \"WA\",\n                  \"postalCode\": \"98001\",\n                  \"country\": \"USA\"\n                }\n              ]\n            }\n          ]\n        },\n        {\n          \"subscriberId\": \"987654321\",\n          \"status\": \"active\",\n          \"order\": 2,\n          \"type\": {\n            \"coding\": [\n              {\n                \"code\": \"PPO\",\n                \"system\": \"http://terminology.hl7.org/CodeSystem/v3-ActCode\",\n                \"display\": \"Preferred Provider Organization\"\n              }\n            ],\n            \"text\": \"Preferred Provider Organization\"\n          },\n          \"identifier\": [\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"MB\",\n                    \"system\": \"http://terminology.hl7.org/CodeSystem/v2-0203\",\n                    \"display\": \"Member Number\"\n                  }\n                ]\n              },\n              \"value\": \"444\"\n            }\n          ],\n          \"period\": {\n            \"start\": \"2020-01-01\",\n            \"end\": \"2022-03-01\"\n          },\n          \"class\": [\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"plan\",\n                    \"system\": \"http://hl7.org/fhir/R4/valueset-coverage-class.html\",\n                    \"display\": \"Plan\"\n                  }\n                ]\n              },\n              \"name\": \"Plan Number\",\n              \"value\": \"333\"\n            },\n            {\n              \"type\": {\n                \"coding\": [\n                  {\n                    \"code\": \"group\",\n                    \"system\": \"http://hl7.org/fhir/R4/valueset-coverage-class.html\",\n                    \"display\": \"Group\"\n                  }\n                ]\n              },\n              \"name\": \"Group Number\",\n              \"value\": \"444\"\n            }\n          ],\n          \"relationship\": {\n            \"coding\": [\n              {\n                \"code\": \"spouse\",\n                \"system\": \"http://terminology.hl7.org/CodeSystem/subscriber-relationship\",\n                \"display\": \"Spouse\"\n              }\n            ],\n            \"text\": \"Spouse\"\n          },\n          \"payor\": [\n            {\n              \"active\": true,\n              \"name\": \"Beta Insurance\",\n              \"identifier\": [\n                {\n                  \"use\": \"official\",\n                  \"system\": \"http://open.epic.com/FHIR/StructureDefinition/payer-id\",\n                  \"value\": \"200\"\n                }\n              ],\n              \"address\": [\n                {\n                  \"line\": [\"456 Elm St\"],\n                  \"city\": \"Othertown\",\n                  \"state\": \"WA\",\n                  \"postalCode\": \"98002\",\n                  \"country\": \"USA\"\n                }\n              ]\n            }\n          ]\n        }\n      ]\n    }\n  }\n}";

    public static String[] extractDateAndTime(String isoDateTime) {
        // Parse the ISO 8601 datetime string
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(isoDateTime);

        // Formatters
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

        // Extract formatted date and time
        String appointmentDate = zonedDateTime.format(dateFormatter);
        String appointmentTime = zonedDateTime.format(timeFormatter);

        return new String[]{appointmentDate, appointmentTime};
    }

    public static String getRandomFutureDate(int maxDaysAhead) {
        LocalDate today = LocalDate.now();
        LocalDate maxFutureDate = today.plusDays(maxDaysAhead);

        long randomDay = ThreadLocalRandom.current().nextLong(today.toEpochDay(), maxFutureDate.toEpochDay() + 1);
        LocalDate randomDate = LocalDate.ofEpochDay(randomDay);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return randomDate.format(formatter);
    }

    public static String parseDate(String inputDate) {
        // Parse input date (yyyy-MM-dd)
        LocalDate date = LocalDate.parse(inputDate);

        // Define desired output format
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        // Format the date
        return date.format(outputFormatter);
    }

    public static void main(String[] args) {
//        log.info("Starting Xealth appointment processing");
//        CustomResponseDTO customResponseDTO = new CustomResponseDTO();
        RestTemplate restTemplate = new RestTemplate();

        try {
            // Step 1: Get OAuth2 token from Xealth auth API
//            String token = getXealthToken(restTemplate);
//            log.info("Successfully obtained Xealth token");

            // Step 2: Use token to fetch appointment data
//            String appointmentData = getXealthAppointmentData(restTemplate, token);
            ObjectMapper objectMapper = new ObjectMapper();
            // Parse the full JSON
            JsonNode rootNode = objectMapper.readTree(data);

// Get the nested nodes
            JsonNode demographicsNode = rootNode.path("datasets").path("demographicsV1");
            JsonNode appointmentNode = rootNode.path("datasets").path("appointmentOrderV2");

// Deserialize nested nodes
            DemographicsV1 demographicsV1 = objectMapper.treeToValue(demographicsNode, DemographicsV1.class);
            AppointmentOrderV2 appointmentOrderV2 = objectMapper.treeToValue(appointmentNode, AppointmentOrderV2.class);
            PatientInfoDTO patientInfoDTO = new PatientInfoDTO();

// ------------------ Name ------------------
            demographicsV1.getNameList().stream()
                    .filter(name -> "official".equalsIgnoreCase(name.getUse()))
                    .findFirst()
                    .ifPresent(name -> {
                        patientInfoDTO.setFirstName(!name.getGiven().isEmpty() ? name.getGiven().get(0) : "");
                        patientInfoDTO.setLastName(!name.getFamily().isEmpty() ? name.getFamily().get(0) : "");
                    });

// ------------------ Basic info ------------------
            patientInfoDTO.setDateOfBirth(parseDate(demographicsV1.getBirthDate()));
            patientInfoDTO.setSex(demographicsV1.getGender());

// ------------------ Telecom ------------------
            demographicsV1.getTelecom().stream()
                    .filter(telecom -> "phone".equalsIgnoreCase(telecom.getSystem()) && Integer.valueOf(1).equals(telecom.getRank()))
                    .map(DemographicsV1.Telecom::getValue)
                    .findFirst()
                    .ifPresent(patientInfoDTO::setCellPhone);

            demographicsV1.getTelecom().stream()
                    .filter(telecom -> "email".equalsIgnoreCase(telecom.getSystem()) && Integer.valueOf(1).equals(telecom.getRank()))
                    .map(DemographicsV1.Telecom::getValue)
                    .findFirst()
                    .ifPresent(patientInfoDTO::setEmail);

// ------------------ MRN ------------------
            patientInfoDTO.setMrn(
                    demographicsV1.getIds().stream()
                            .filter(id -> "mrn".equalsIgnoreCase(id.getType()))
                            .map(DemographicsV1.Id::getId)
                            .findFirst()
                            .orElse("")
            );

// ------------------ Address ------------------
            if (!demographicsV1.getAddress().isEmpty()) {
                DemographicsV1.Address addr = demographicsV1.getAddress().get(0);
                patientInfoDTO.setAddress(!addr.getLine().isEmpty() ? addr.getLine().get(0) : "");
                patientInfoDTO.setAddress2(addr.getLine().size() > 1 ? addr.getLine().get(1) : "");
                patientInfoDTO.setCity(addr.getCity());
                patientInfoDTO.setState(addr.getState());
                patientInfoDTO.setZip(addr.getPostalCode());
                patientInfoDTO.setCountry(addr.getCountry());
            }

// ------------------ Appointment ------------------
            if (appointmentOrderV2 != null) {
                String[] dateAndTime = extractDateAndTime(appointmentOrderV2.getAppointmentStartDateTime());
//                patientInfoDTO.setAppointmentDate(dateAndTime[0]);
                patientInfoDTO.setAppointmentDate(getRandomFutureDate(5));
                patientInfoDTO.setAppointmentTime(dateAndTime[1]);
                patientInfoDTO.setAppointmentReason(appointmentOrderV2.getSchedulingStatusText());
                patientInfoDTO.setExternalAppointmentId(appointmentOrderV2.getAppointmentId());

                // Account provider
                appointmentOrderV2.getAttendingProvider().stream().findFirst()
                        .ifPresent(provider -> patientInfoDTO.setAccountProviderName(provider.getGivenName() + " " + provider.getFamilyName()));

                // Referring provider
                appointmentOrderV2.getReferringProvider().stream().findFirst()
                        .ifPresent(provider -> patientInfoDTO.setReferringProvider(provider.getGivenName() + " " + provider.getFamilyName()));
            }
            patientInfoDTO.setSite("Novant");
            patientInfoDTO.setSource("Xealth");
            callAppointmentApi(patientInfoDTO);
//            log.info("Successfully fetched Xealth appointment data");

            // Step 3: Process the data and return response
//            customResponseDTO.setStatus(MessageConstants.SUCCESS);
//            customResponseDTO.setStatusCode(StatusCode.SUCCESS.getstatusCode());
//            customResponseDTO.setMessage("Xealth appointment data fetched successfully");
//            customResponseDTO.setData(appointmentData);

        } catch (Exception e) {
            System.out.println(e);
//            log.error("Error processing Xealth appointment: {}", e.getMessage(), e);
//            customResponseDTO.setStatus(MessageConstants.FAILURE);
//            customResponseDTO.setStatusCode(StatusCode.INTERNAL_SERVER_ERROR.getstatusCode());
//            customResponseDTO.setMessage("Failed to process Xealth appointment: " + e.getMessage());
        }

//        return ResponseEntity.ok().body(customResponseDTO);
    }

    private static String getXealthToken(RestTemplate restTemplate) {
        String authUrl = "https://auth-sandbox.xealth.io/oauth2/token";

        // Set up headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/x-www-form-urlencoded");
        headers.set("Cookie", "XSRF-TOKEN=6a2e370d-d21a-44c6-aea6-ecdf99a33f9e");
        // Add Authorization header (same as in your curl)
        headers.set("Authorization", "Basic MnNmbXE5MWFnZ3A3aXNsOGMxOWEzbmppYWQ6M2QzdmRicW90bmsyMDhobXUzcHY5NWNwYXV2aTI2djFnNXU0Y2E0aHFtc3Rsa3BldjA3");

        // Set up request body
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "client_credentials");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

//        log.info("Calling Xealth auth API: {}", authUrl);
        ResponseEntity<String> response = restTemplate.exchange(authUrl, HttpMethod.POST, request, String.class);

//        if (response.getStatusCode().is2xxSuccessful()) {?
//            log.info("Xealth auth API response: {}", response.getBody());
            // Parse the JSON response to extract access_token
            // For now, returning the full response - you may want to parse JSON properly
            return response.getBody();
//        } else {
//            throw new RuntimeException("Failed to get token from Xealth auth API. Status: " + response.getStatusCode());
//        }
    }

    private static String getXealthAppointmentData(RestTemplate restTemplate, String token) {
        String appointmentUrl = "https://api-sandbox.xealth.io/v2/partner/read/order/artificialhealthcare/49aad97d-10ba-4ee5-b4a8-e5656f0e9a41";

        // Set up headers with Bearer token
        HttpHeaders headers = new HttpHeaders();
        // Extract access_token from the token response (assuming it's JSON)
        String accessToken = extractAccessToken(token);
        headers.set("Authorization", "Bearer " + accessToken);
        headers.set("Content-Type", "application/json");

        HttpEntity<String> request = new HttpEntity<>(headers);

//        log.info("Calling Xealth appointment API: {}", appointmentUrl);
        ResponseEntity<String> response = restTemplate.exchange(appointmentUrl, HttpMethod.GET, request, String.class);

//        if (response.getStatusCode().is2xxSuccessful()) {
//            log.info("Xealth appointment API response: {}", response.getBody());
            return response.getBody();
//        } else {
//            throw new RuntimeException("Failed to get appointment data from Xealth API. Status: " + response.getStatusCode());
//        }
    }

    private static  String extractAccessToken(String tokenResponse) {
        // Parse JSON response to extract access_token
        try {
            if (tokenResponse != null && tokenResponse.contains("\"access_token\"")) {
                // Find the access_token field in the JSON response
                String[] parts = tokenResponse.split("\"access_token\"");
                if (parts.length > 1) {
                    // Get the part after "access_token"
                    String tokenPart = parts[1];
                    // Find the colon and extract the value between quotes
                    int colonIndex = tokenPart.indexOf(":");
                    if (colonIndex != -1) {
                        String valuePart = tokenPart.substring(colonIndex + 1).trim();
                        // Remove leading quote
                        if (valuePart.startsWith("\"")) {
                            valuePart = valuePart.substring(1);
                        }
                        // Find the closing quote
                        int endQuoteIndex = valuePart.indexOf("\"");
                        if (endQuoteIndex != -1) {
                            return valuePart.substring(0, endQuoteIndex);
                        }
                    }
                }
            }
        } catch (Exception e) {
//            log.warn("Failed to parse access token from response: {}", e.getMessage());
        }

        // Fallback - return the full response if parsing fails
//        log.warn("Could not extract access_token from response: {}", tokenResponse);
        return tokenResponse;
    }


    public static void callAppointmentApi(PatientInfoDTO patientInfoDTO) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        // Base URL with path variables
        String url = "https://dev-careportal.ambrygen.com//api-exchange/mirth/v4/patient/scheduling";

        // Path variables
        Map<String, String> uriVariables = new HashMap<>();
        uriVariables.put("patientMrn", "radnet_mrn_012");
        uriVariables.put("appointmentMrn", "radnet_mrn_112");

        // Build URL with query parameters
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url)
                .queryParam("accountId", 1666);

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "ApiKey M8JXykuNiGiiNs+zKM/cag==");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("patientInfo", patientInfoDTO);

        // Create request entity
        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        printCurl(url, headers, requestBody, HttpMethod.POST);

        try {
            // Make POST call
            ResponseEntity<String> response = restTemplate.exchange(
                    builder.buildAndExpand(uriVariables).toUri(),
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            System.out.println("Status Code: " + response.getStatusCode());
            System.out.println("Response Body: " + response.getBody());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printCurl(String url, HttpHeaders headers, Object body, HttpMethod method) throws Exception {
        StringBuilder curl = new StringBuilder("curl");

        // Method
        if (method != HttpMethod.GET) {
            curl.append(" -X ").append(method.name());
        }

        // Headers
        headers.forEach((key, values) -> values.forEach(value ->
                curl.append(" -H '").append(key).append(": ").append(value).append("'")
        ));

        // Body
        if (body != null) {
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonBody = objectMapper.writeValueAsString(body);  // convert DTO to JSON
            curl.append(" -d '").append(jsonBody).append("'");
        }

        // URL
        curl.append(" '").append(url).append("'");

        System.out.println("Equivalent cURL command:");
        System.out.println(curl.toString());
    }
}
