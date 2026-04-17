package com.company.node.Controller;

import com.company.node.Repository.NodeRepository;
import com.company.node.Entity.Node;
import com.company.node.Service.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/nodes")
public class NodeController
{
    @Autowired
    private NodeService nodeService;

    @PostMapping("/register")
    public String postNode(@RequestBody Node node)
    {
        nodeService.saveNode(node);
        return "Registration completed successfully";
    }

}
