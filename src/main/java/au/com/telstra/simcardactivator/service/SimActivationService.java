package au.com.telstra.simcardactivator.service;

import au.com.telstra.simcardactivator.model.ActuatorRequest;
import au.com.telstra.simcardactivator.model.ActuatorResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SimActivationService {

    private final RestTemplate restTemplate;
    private static final String ACTUATOR_URL = "http://localhost:8444/actuate";

    public SimActivationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean activateSim(String iccid) {
        ActuatorRequest request = new ActuatorRequest(iccid);

        ActuatorResponse response =
                restTemplate.postForObject(ACTUATOR_URL, request, ActuatorResponse.class);

        return response != null && response.isSuccess();
    }
}
