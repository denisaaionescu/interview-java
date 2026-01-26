package com.inginerie.software.ejb;

import com.inginerie.software.common.application.MessageDto;
import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.Message;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class MessageBean {
    private static final Logger LOG = Logger.getLogger(MessageBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    public void createMessage(String content, Long senderId, Long applicationId) {
        Message message = new Message();
        message.setContent(content);
        message.setSentDate(new Date());
        message.setSenderId(senderId);
        Application application = entityManager.find(Application.class, applicationId);
        message.setApplication(application);
        application.getMessages().add(message);

        entityManager.persist(message);
        entityManager.flush();
    }

    public List<MessageDto> copyMessagesToDtoList(List<Message> messages) {
        List<MessageDto> messageDtos = new ArrayList<>();
        for (Message message : messages) {
            MessageDto dto = copyMessageToDto(message);
            messageDtos.add(dto);
        }
        return messageDtos;
    }

    private MessageDto copyMessageToDto(Message message) {
        return new MessageDto(
                message.getId(),
                message.getSenderId(),
                message.getContent(),
                message.getSentDate()
        );
    }
}
