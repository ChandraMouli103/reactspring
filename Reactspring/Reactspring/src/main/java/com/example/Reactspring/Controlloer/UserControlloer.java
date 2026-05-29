package com.example.Reactspring.Controlloer;

import com.example.Reactspring.Exceptions.UserNotFoundException;
import com.example.Reactspring.Model.User;
import com.example.Reactspring.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UserControlloer
{
    @Autowired

    private UserRepository userRepository;



    @PostMapping("/User")
    User newUser(@RequestBody User newUser)
    {
        return userRepository.save(newUser);
    }
    @GetMapping("/User")
    List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    @GetMapping("/User/{id}")
    User getUserById(@PathVariable Long id)
    {
        return userRepository.findById(id)
        .orElseThrow(()-> new UserNotFoundException(id));
    }

    @PutMapping("/User/{id}")
    User updateUser(@RequestBody User NewUser,@PathVariable Long id)
    {
        return userRepository.findById(id)
                .map(User ->
                {
                    User.setName(NewUser.getName());
                    User.setSurname(NewUser.getSurname());
                    User.setFathersname(NewUser.getFathersname());
                    User.setContact(NewUser.getContact());
                    User.setVillage(NewUser.getVillage());
                    User.setDate(NewUser.getDate());
                    User.setVerity(NewUser.getVerity());
                    User.setPackets(NewUser.getPackets());
                    User.setTraces(NewUser.getTraces());
                    return userRepository.save(User);
                }).orElseThrow(()->new UserNotFoundException(id));
    }

    @DeleteMapping("User/{id}")
    String deleteUser(@PathVariable Long id)
    {
        if(!userRepository.existsById(id))
        {
            throw  new UserNotFoundException(id);
        }
        userRepository.deleteById(id);

        return "User with id"+id+" has been deleted Success,";
    }

}

