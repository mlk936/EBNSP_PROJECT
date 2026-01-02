package bf.mlk.ebnsp.users.mapper;

import bf.mlk.ebnsp.users.dto.AdminDto;
import bf.mlk.ebnsp.users.dto.AgentDto;
import bf.mlk.ebnsp.users.dto.UtilisateurCreateDto;
import bf.mlk.ebnsp.users.dto.UtilisateurDto;
import bf.mlk.ebnsp.users.model.Admin;
import bf.mlk.ebnsp.users.model.Agent;
import bf.mlk.ebnsp.users.model.Utilisateur;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface UtilisateurMapper {

    UtilisateurDto toDto(Utilisateur u);

    AgentDto toAgentDto(Agent a);
    Agent toAgentEntity(AgentDto dto);

    AdminDto toAdminDto(Admin a);
    Admin toAdminEntity(AdminDto dto);


    default Utilisateur toEntity(UtilisateurCreateDto createDto) {
        if (createDto.getRole() != null && createDto.getRole().equalsIgnoreCase("ADMIN")) {
            return toAdminEntityFromCreateDto(createDto);
        } else {
            return toAgentEntityFromCreateDto(createDto);
        }
    }

    // Méthodes concrètes pour convertir un UtilisateurCreateDto vers Agent/Admin
    Agent toAgentEntityFromCreateDto(UtilisateurCreateDto dto);
    Admin toAdminEntityFromCreateDto(UtilisateurCreateDto dto);
}
