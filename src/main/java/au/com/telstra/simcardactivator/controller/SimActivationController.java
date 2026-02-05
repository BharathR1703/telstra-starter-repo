package au.com.telstra.simcardactivator.controller;

import au.com.telstra.simcardactivator.model.SimActivationRequest;
import au.com.telstra.simcardactivator.service.SimActivationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sim")
public class SimActivationController {

    private final SimActivationService activationService;

    public SimActivationController(SimActivationService activationService) {
        this.activationService = activationService;
    }

    @PostMapping("/activate")
    public ResponseEntity<String> activateSim(@RequestBody SimActivationRequest request) {

        boolean success = activationService.activateSim(request.getIccid());

        if (success) {
            System.out.println("SUCCESS: " + request.getIccid());
            return ResponseEntity.ok("SIM activated");
        } else {
            System.out.println("FAILED: " + request.getIccid());
            return ResponseEntity.status(500).body("Activation failed");
        }
    }
}
