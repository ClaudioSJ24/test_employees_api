package com.invex.employees_api.services;

import com.invex.employees_api.messaging.ReplayInbox;
import com.invex.employees_api.models.dto.Command;
import com.invex.employees_api.models.dto.EmployeeDto;
import com.invex.employees_api.models.dto.Reply;
import com.invex.employees_api.models.enums.CommandType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class EmployeeCommandServiceImpl implements EmployeeCommandService {

    private final StreamBridge streamBridge;
    private final ReplayInbox replayInbox;

    private static final Logger logger = LoggerFactory.getLogger(EmployeeCommandServiceImpl.class);

    public EmployeeCommandServiceImpl(StreamBridge streamBridge, ReplayInbox replayInbox) {
        this.streamBridge = streamBridge;
        this.replayInbox = replayInbox;
    }

    @Override
    public Reply<?> sendCreateCommandAndAwait(EmployeeDto employeeDto, Duration duration) {

        return this.sendAndAwait(duration, new Command<>(CommandType.CREATE, null, employeeDto));

    }

    @Override
    public Reply<?> sendUpdateCommandAndAwait(EmployeeDto employeeDto, Long id, Duration duration) {

        return sendAndAwait(duration, new Command<>(CommandType.PUT, id, employeeDto));

    }

    @Override
    public Reply<?> sendDeleteCommandAndAwait(Long id, Duration duration) {

        return sendAndAwait(duration, new Command<>(CommandType.DELETE, id, null));

    }

    @Override
    public Reply<?> sendGetIdCommandAndAwait(Long id, Duration duration) {

        return sendAndAwait(duration, new Command<>(CommandType.GET_ID, id, null));
    }

    @Override
    public Reply<?> sendGetNameCommandAndAwait(String name, Duration duration) {


        return null;
    }

    @Override
    public Reply<?> sendGetAllCommandAndAwait(Duration duration) {

        return sendAndAwait(duration, new Command<>(CommandType.GET_ALL, null, null));

    }

    private Reply<?> sendAndAwait(Duration duration, Command<EmployeeDto> cmd) {
        String correlationId = UUID.randomUUID().toString();
        logger.info("API products Client creating product with correlationId={} ", correlationId);
        Message<Command<EmployeeDto>> message = MessageBuilder.withPayload(cmd)
                .setHeader("correlationId", correlationId)
                .build();

        CompletableFuture<Reply<?>> future = replayInbox.register(correlationId);

        boolean sent = this.streamBridge.send("name-topic-commands-out-0", message);

        if (!sent) {
            throw new IllegalStateException("Unable to send command kafka");
        }

        try {
            return future.get(duration.toMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new RuntimeException(e);
        }
    }
}
