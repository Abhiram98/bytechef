/*
 * Copyright 2025 ByteChef
 *
 * Licensed under the ByteChef Enterprise license (the "Enterprise License");
 * you may not use this file except in compliance with the Enterprise License.
 */

package com.bytechef.ee.platform.component.remote.client.facade;

import com.bytechef.component.definition.Authorization;
import com.bytechef.ee.platform.component.remote.client.AbstractWorkerClient;
import com.bytechef.ee.remote.client.DefaultRestClient;
import com.bytechef.platform.component.domain.OAuth2AuthorizationParameters;
import com.bytechef.platform.component.facade.ConnectionDefinitionFacade;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;

/**
 * @version ee
 *
 * @author Ivica Cardic
 */
@Component
public class RemoteConnectionDefinitionFacadeClient extends AbstractWorkerClient
    implements ConnectionDefinitionFacade {

    private static final String CONNECTION_DEFINITION_FACADE = "/connection-definition-facade";

    public RemoteConnectionDefinitionFacadeClient(
        DefaultRestClient defaultRestClient, DiscoveryClient discoveryClient, ObjectMapper objectMapper) {

        super(defaultRestClient, discoveryClient, objectMapper);
    }

    @Override
    public Authorization.AuthorizationCallbackResponse executeConnectionCallback(
        String componentName, int connectionVersion, String connectionName,
        Map<String, ?> connectionParameters, String redirectUri) {

        return defaultRestClient.post(
            uriBuilder -> toUri(
                uriBuilder, componentName, CONNECTION_DEFINITION_FACADE + "/execute-authorization-callback"),
            new ConnectionCallbackRequest(
                componentName, connectionVersion, connectionName, connectionParameters, redirectUri),
            Authorization.AuthorizationCallbackResponse.class);
    }

    @Override
    public OAuth2AuthorizationParameters getOAuth2ConnectionParameters(
        String componentName, int connectionVersion, String connectionName,
        Map<String, ?> connectionParameters) {

        return defaultRestClient.post(
            uriBuilder -> toUri(
                uriBuilder, componentName, CONNECTION_DEFINITION_FACADE + "/get-oauth2-authorization-parameters"),
            new ConnectionRequest(componentName, connectionVersion, connectionName, connectionParameters),
            OAuth2AuthorizationParameters.class);
    }

    private record ConnectionCallbackRequest(
        String componentName, int connectionVersion, String connectionName, Map<String, ?> connectionParameters,
        String redirectUri) {
    }

    private record ConnectionRequest(
        String componentName, int connectionVersion, String connectionName, Map<String, ?> connectionParameters) {
    }
}
