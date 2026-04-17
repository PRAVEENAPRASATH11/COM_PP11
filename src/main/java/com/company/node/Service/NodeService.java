package com.company.node.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.company.node.Repository.NodeRepository;
import com.company.node.Entity.Node;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NodeService {
    @Autowired
    private NodeRepository nodeRepository;

    public Node saveNode(Node node)
    {
        node.setCreatedAt(LocalDateTime.now());
        return nodeRepository.save(node);
    }

}
