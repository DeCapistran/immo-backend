package com.immo.immo.service.impl.messagerie;

import com.immo.immo.dto.messagerie.ConversationDTO;
import com.immo.immo.mapper.messagerie.ConversationMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.messagerie.Conversation;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.messagerie.ConversationRepository;
import com.immo.immo.service.messagerie.IConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ConversationServiceImpl implements IConversationService {

    private final ConversationRepository repo;
    private final AnnonceRepository annonceRepo;
    private final ConversationMapper mapper;

    @Override
    public ConversationDTO createPourAnnonce(UUID annonceId) {
        Annonce a = annonceRepo.findById(annonceId).orElseThrow(NoSuchElementException::new);
        Conversation c = Conversation.builder().annonce(a).creeLe(OffsetDateTime.now()).build();
        return mapper.toDto(repo.save(c));
    }

    @Transactional(readOnly = true)
    @Override
    public ConversationDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public List<ConversationDTO> pourAnnonce(UUID annonceId) {
        return repo.findByAnnonceId(annonceId).stream().map(mapper::toDto).toList();
    }
}

