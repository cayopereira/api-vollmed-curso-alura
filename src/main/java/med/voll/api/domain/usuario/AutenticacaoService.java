package med.voll.api.domain.usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
// @Service para dizer que esta classe é um serviço
@Service
public class AutenticacaoService implements UserDetailsService {//UserDetailsService para dizer que é uma classe de serviço de autenticação
    @Autowired //injeção de dependência do UsuarioRepository
    private UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // quando o usuário efetuar o login, o Spring busca pela classe AutenticacaoService -
        // por ser a responsável por implementar a UserDetailsService -
        // e chama o metodo loadUserByUsername, passando o username digitado no formulário de login
        return repository.findByLogin(username);
    }

}
