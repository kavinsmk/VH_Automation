package Utils;

import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class PolicyDetails {


    ObjectMapper objectMapper = new ObjectMapper();
    JsonNode jsonNode;

    {
        try {
            jsonNode = objectMapper.readTree(new File("mydata.json"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public String totalMembers;
    public String startDate;
    public String issueDate;
    public String commission;
    public String networkType;
    public String refundCondition;
    public String creditNoteDuration;
    public String maternityMin;
    public String maternityMax;
    public String tpaFees;
    public String adminCost;
    public String assistAmerica;
    public String premiumCharges;
    public String policyFees;
    public String type;




}
