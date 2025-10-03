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

package com.bytechef.platform.configuration.web.graphql;

import com.bytechef.atlas.coordinator.annotation.ConditionalOnCoordinator;
import com.bytechef.platform.configuration.domain.McpTool;
import com.bytechef.platform.configuration.service.McpToolService;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

/**
 * GraphQL controller for managing {@link McpTool} entities.
 *
 * @author Ivica Cardic
 */
@Controller
@ConditionalOnCoordinator
public class McpActionGraphQlController {

    private final McpToolService mcpActionService;

    @SuppressFBWarnings("EI")
    public McpActionGraphQlController(McpToolService mcpActionService) {
        this.mcpActionService = mcpActionService;
    }

    @QueryMapping
    public McpTool mcpAction(@Argument long id) {
        return mcpActionService.fetchMcpTool(id)
            .orElse(null);
    }

    @QueryMapping
    public List<McpTool> mcpActions() {
        return mcpActionService.getMcpTools();
    }

    @QueryMapping
    public List<McpTool> mcpActionsByComponentId(@Argument long mcpComponentId) {
        return mcpActionService.getMcpToolsByComponentId(mcpComponentId);
    }
}
