package glsi.api.projectdemo.resolver;

import glsi.api.projectdemo.dto.AuthDTO;
import glsi.api.projectdemo.dto.LoginDTO;
import glsi.api.projectdemo.dto.RegisterDTo;
import glsi.api.projectdemo.service.AurhService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
class AuthResolver {

    private AurhService authService;

    @MutationMapping
    public AuthDTO register(@Argument RegisterDTo request) {
        return authService.register(request);
    }

    @MutationMapping
    public AuthDTO login(@Argument LoginDTO request) {
        return authService.login(request);
    }

    @QueryMapping
    public String hello() {
        return "hello my first api graphQl";
    }

}
