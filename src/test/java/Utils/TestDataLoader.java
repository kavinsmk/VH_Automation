package Utils;

import DriverInstance.driverInstance;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class TestDataLoader extends driverInstance {

    public static String Env = getEnv();


    public static PolicyDetails loadPolicyDetails(String filePath){


        ObjectMapper mapper = new ObjectMapper();

        try {
            InputStream is = TestDataLoader.class.getClassLoader().getResourceAsStream("CorporatePolicyDetails.json");
            if (is == null) {
                throw new RuntimeException("File not found in classpath: CorporatePolicyDetails.json");
            }
//            return mapper.readValue(new File(filePath),PolicyDetails.class);
            return mapper.readValue(is, PolicyDetails.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data from JSON file: " + filePath, e);
        }
    }

    public static String productName;
    public static String branch;
    public static String GroupId;
    public static String totalMembers;
    public static String commission;
    public static String type;
    public static String networkType;
    public static String refundCondition;
    public static String businessType;
    public static String creditNoteDuration;
    public static String maternityMin;
    public static String maternityMax;
    public static String tpaFees;
    public static String PricingQuotationNo;
    public static String assistAmerica;



    static {
        try {

            File jsonFile = new File(CorPolicyDetails);

            ObjectMapper mapper = new ObjectMapper();

            JsonNode node = mapper.readTree(jsonFile);

            String print = mapper.writeValueAsString(node);

            JsonNode policyDetails = node.path(Env).path("policyDetails");

            productName = policyDetails.path("productName").asText();
            branch = policyDetails.path("branch").asText();
            GroupId = policyDetails.path("GroupId").asText();
            totalMembers = policyDetails.path("totalMembers").asText();

            commission = policyDetails.path("commission").asText();
            type = policyDetails.path("type").asText();
            networkType = policyDetails.path("networkType").asText();
            refundCondition = policyDetails.path("refundCondition").asText();
            businessType = policyDetails.path("type").asText();
            creditNoteDuration = policyDetails.path("creditNoteDuration").asText();
            maternityMin = policyDetails.path("maternityMin").asText();
            maternityMax = policyDetails.path("maternityMax").asText();
            tpaFees = policyDetails.path("tpaFees").asText();
            PricingQuotationNo = policyDetails.path("PricingQuotationNo").asText();
            assistAmerica = policyDetails.path("assistAmerica").asText();






        } catch (Exception e) {
            throw new RuntimeException("Failed to load test data from JSON file", e);
        }
    }


}
