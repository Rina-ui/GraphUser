package glsi.api.projectdemo.service;

import glsi.api.projectdemo.dto.AuthDTO;
import glsi.api.projectdemo.dto.LoginDTO;
import glsi.api.projectdemo.dto.RegisterDTo;

public interface AurhService {

    //methodes pour creer inscrire, connecter un user
    AuthDTO register(RegisterDTo request);
    AuthDTO login(LoginDTO request);


}
