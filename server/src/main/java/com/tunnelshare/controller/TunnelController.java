package com.tunnelshare.controller;

import com.tunnelshare.entity.Tunnel;
import com.tunnelshare.entity.User;
import com.tunnelshare.repository.UserRepository;
import com.tunnelshare.service.TunnelService;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tunnel")
@RequiredArgsConstructor
public class TunnelController {

    private final TunnelService tunnelService;
    private final UserRepository userRepository;

    @Value("${jwt.secret}")
    private String jwtSecret;

    private User getUserFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }
        String token = authHeader.substring(7);
        String email = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody().getSubject();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/create")
    public Tunnel createTunnel(HttpServletRequest request, @RequestBody Map<String, String> body) {
        User user = getUserFromRequest(request);
        int localPort = Integer.parseInt(body.get("localPort"));
        String protocol = body.get("protocol");
        return tunnelService.createTunnel(user, localPort, protocol);
    }

    @GetMapping("/list")
    public List<Tunnel> listTunnels(HttpServletRequest request) {
        User user = getUserFromRequest(request);
        return tunnelService.listTunnels(user);
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, String> deleteTunnel(HttpServletRequest request, @PathVariable Long id) {
        User user = getUserFromRequest(request);
        tunnelService.deleteTunnel(user, id);
        return Map.of("status", "deleted");
    }
}
