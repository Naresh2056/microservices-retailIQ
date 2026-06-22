package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "exception-event", url = "http://localhost:80")
public interface ExceptionClient {

    @PostMapping("/api/internal/createException")
    void createException(@RequestBody ExceptionRequest request);

    class ExceptionRequest {
        private String type;
        private String referenceId;
        private String severity;

        public ExceptionRequest() {}

        public ExceptionRequest(String type, String referenceId, String severity) {
            this.type = type;
            this.referenceId = referenceId;
            this.severity = severity;
        }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getReferenceId() { return referenceId; }
        public void setReferenceId(String referenceId) { this.referenceId = referenceId; }
        public String getSeverity() { return severity; }
        public void setSeverity(String severity) { this.severity = severity; }
    }
}