package com.immo.immo.service.impl.messagerie;

import com.immo.immo.repository.messagerie.ParticipantConversationRepository;
import com.immo.immo.modele.messagerie.ParticipantConversation;
import com.immo.immo.modele.messagerie.ParticipantConversationId;
import com.immo.immo.service.messagerie.IParticipantConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ParticipantConversationServiceImpl implements IParticipantConversationService {

    private final ParticipantConversationRepository repo;

    @Override
    public void ajouter(UUID conversationId, UUID utilisateurId) {
        ParticipantConversationId id = new ParticipantConversationId(conversationId, utilisateurId);
        if (!repo.existsById(id)) {
            repo.save(ParticipantConversation.builder().id(id).build());
        }
    }

    @Override
    public void retirer(UUID conversationId, UUID utilisateurId) {
        repo.deleteById(new ParticipantConversationId(conversationId, utilisateurId));
    }

    @Transactional(readOnly = true)
    @Override
    public boolean estParticipant(UUID conversationId, UUID utilisateurId) {
        return repo.existsById(new ParticipantConversationId(conversationId, utilisateurId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<UUID> participants(UUID conversationId) {
        return repo.findByIdConversationId(conversationId).stream()
                .map(pc -> pc.getId().getUtilisateurId()).toList();
    }
}

