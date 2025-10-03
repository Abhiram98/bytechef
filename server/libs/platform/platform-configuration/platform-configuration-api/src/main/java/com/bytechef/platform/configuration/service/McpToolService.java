/*
 * Copyright 2025 ByteChef
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.bytechef.platform.configuration.service;

import com.bytechef.platform.configuration.domain.McpTool;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing {@link McpTool} entities.
 *
 * @author Ivica Cardic
 */
public interface McpToolService {

    /**
     * Creates a new MCP action.
     *
     * @param mcpTool the MCP action to create
     * @return the created MCP action
     */
    McpTool create(McpTool mcpTool);

    /**
     * Updates an existing MCP action.
     *
     * @param mcpTool the MCP action to update
     * @return the updated MCP action
     */
    McpTool update(McpTool mcpTool);

    /**
     * Deletes an MCP action by ID.
     *
     * @param mcpToolId the ID of the MCP action to delete
     */
    void delete(long mcpToolId);

    /**
     * Fetches an MCP action by ID.
     *
     * @param mcpToolId the ID of the MCP action to fetch
     * @return the MCP action, or empty if not found
     */
    Optional<McpTool> fetchMcpTool(long mcpToolId);

    /**
     * Gets all MCP actions.
     *
     * @return a list of all MCP actions
     */
    List<McpTool> getMcpTools();

    /**
     * Gets all MCP actions for a specific MCP component.
     *
     * @param mcpComponentId the ID of the MCP component
     * @return a list of MCP actions for the specified component
     */
    List<McpTool> getMcpToolsByComponentId(long mcpComponentId);
}
