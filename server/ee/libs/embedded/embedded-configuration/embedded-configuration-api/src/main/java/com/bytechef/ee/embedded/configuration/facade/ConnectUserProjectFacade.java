/*
 * Copyright 2025 ByteChef
 *
 * Licensed under the ByteChef Enterprise license (the "Enterprise License");
 * you may not use this file except in compliance with the Enterprise License.
 */

package com.bytechef.ee.embedded.configuration.facade;

import com.bytechef.ee.embedded.configuration.dto.ConnectUserProjectWorkflowDTO;
import com.bytechef.platform.constant.Environment;
import java.util.List;

/**
 * @version ee
 *
 * @author Ivica Cardic
 */
public interface ConnectUserProjectFacade {

    String createConnectedUserProjectWorkflow(
        String externalUserId, String definition, Environment environment);

    void deleteConnectedUserProjectWorkflow(String externalUserId, String workflowReferenceCode, Environment environment);

    void enableConnectedUserProjectWorkflow(
        String externalUserId, String workflowReferenceCode, boolean enable, Environment environment);

    ConnectUserProjectWorkflowDTO
    getConnectedUserProjectWorkflow(String externalUserId, String workflowReferenceCode, Environment environment);

    List<ConnectUserProjectWorkflowDTO> getConnectedUserProjectWorkflows(String externalUserId, Environment environment);

    void publishConnectedUserProjectWorkflow(
        String externalUserId, String workflowReferenceCode, String description, Environment environment);

    void updateConnectedUserProjectWorkflow(
        String externalUserId, String workflowReferenceCode, String definition, Environment environment);
}
