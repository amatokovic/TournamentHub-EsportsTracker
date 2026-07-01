package hr.tvz.tourneyhub.tourneyhubapp.security;

import hr.tvz.tourneyhub.tourneyhubapp.model.AppUser;
import hr.tvz.tourneyhub.tourneyhubapp.model.Authority;
import hr.tvz.tourneyhub.tourneyhubapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Korisnik nije pronađen: " + username);
        }
        List<Authority> authorityList = user.getAuthorities();
        String[] roles = new String[authorityList.size()];
        for (int i = 0; i < authorityList.size(); i++) {
            roles[i] = authorityList.get(i).getName();
        }
        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(roles)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
