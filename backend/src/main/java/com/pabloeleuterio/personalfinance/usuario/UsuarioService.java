package com.pabloeleuterio.personalfinance.usuario;

import com.pabloeleuterio.personalfinance.exception.ContatoInvalidoException;
import com.pabloeleuterio.personalfinance.exception.ContatoJaCadastradoException;
import com.pabloeleuterio.personalfinance.exception.CredenciaisInvalidasException;
import com.pabloeleuterio.personalfinance.usuario.dto.LoginUsuarioRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.pabloeleuterio.personalfinance.usuario.dto.CadastroUsuarioRequest;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;

    }

    private void validaContato(String contato){
        boolean email = contato.contains("@");

        if (email){
            boolean formatoValido = contato.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
            if (!formatoValido){
                throw new ContatoInvalidoException("Informe um e-mail ou telefone válido!");
            }
            if (usuarioRepository.existsByEmail(contato)){
                throw new ContatoJaCadastradoException("E-mail já cadastrado!");
            }
        }else{
            boolean formatoValido = contato.matches("\\d{11}");
            if (!formatoValido){
                throw new ContatoInvalidoException("Informe um e-mail ou telefone válido!");
            }
            if (usuarioRepository.existsByTelefone(contato)){
                throw new ContatoJaCadastradoException("Telefone já cadastrado!");
            }
        }
    }

    public void cadastrar(CadastroUsuarioRequest dados){
        validaContato(dados.contato());
        String senhaCriptografada = passwordEncoder.encode(dados.senha());

        String email = dados.contato().contains("@") ? dados.contato() : null;
        String telefone = dados.contato().contains("@") ? null : dados.contato();

        Usuario usuario = new Usuario(
                dados.nome(),
                email,
                telefone,
                senhaCriptografada
        );
        usuarioRepository.save(usuario);
    }

    public void login(LoginUsuarioRequest dados){
        Optional<Usuario> usuario;
        if(dados.contato().contains("@")){
            usuario = usuarioRepository.findByEmail(dados.contato());
        }else{
            usuario = usuarioRepository.findByTelefone(dados.contato());
        }

        if (usuario.isPresent()){
            Usuario usuarioEncontrado = usuario.get();
            boolean senhaCorreta = passwordEncoder.matches(dados.senha(), usuarioEncontrado.getSenha());
            if (!senhaCorreta){
                throw new CredenciaisInvalidasException("Login ou senha incorretos!!");
            }
        }else{
            throw new CredenciaisInvalidasException("Login ou senha incorretos!!");
        }
    }
}