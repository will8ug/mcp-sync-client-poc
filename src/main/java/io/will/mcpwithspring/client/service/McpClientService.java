package io.will.mcpwithspring.client.service;

import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class McpClientService {
    private final List<McpSyncClient> mcpClients;

    public McpClientService(List<McpSyncClient> mcpClients) {
        this.mcpClients = mcpClients;
    }

    public int countMcpClients() {
        return mcpClients.size();
    }
}
