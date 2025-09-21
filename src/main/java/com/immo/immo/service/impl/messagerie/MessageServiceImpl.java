package com.immo.immo.service.impl.messagerie;

import com.immo.immo.dto.messagerie.MessageDTO;
import com.immo.immo.mapper.messagerie.MessageMapper;
import com.immo.immo.modele.messagerie.Conversation;
import com.immo.immo.modele.messagerie.Message;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.messagerie.ConversationRepository;
import com.immo.immo.repository.messagerie.MessageRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.messagerie.IMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MessageServiceImpl implements IMessageService {

    private final MessageRepository repo;
    private final ConversationRepository convRepo;
    private final UtilisateurRepository userRepo;
    private final MessageMapper mapper;

    @Override
    public MessageDTO envoyer(UUID conversationId, UUID expediteurId, String contenu) {
        Conversation c = convRepo.findById(conversationId).orElseThrow(NoSuchElementException::new);
        Utilisateur u = userRepo.findById(expediteurId).orElseThrow(NoSuchElementException::new);
        Message m = Message.builder().conversation(c).expediteur(u).contenu(contenu).envoyeLe(OffsetDateTime.now()).build();
        return mapper.toDto(repo.save(m));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<MessageDTO> messages(UUID conversationId, Pageable pageable) {
        return repo.findByConversationIdOrderByEnvoyeLeAsc(conversationId, pageable).map(mapper::toDto);
    }
}

