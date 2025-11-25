package tn.sesame.hrmanagement.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.sesame.hrmanagement.repository.UserRepository;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class UserService {
    @Autowired
    private UserRepository userRepository;
}
