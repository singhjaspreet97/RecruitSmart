package com.jaspreet.recruitsmart.repository;

import com.jaspreet.recruitsmart.model.entity.Interview;
import com.jaspreet.recruitsmart.model.enums.InterviewPlatform;
import com.jaspreet.recruitsmart.model.enums.InterviewStatus;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.GetItemResponse;
import software.amazon.awssdk.services.dynamodb.model.ScanRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanResponse;

import java.time.Instant;
import java.util.*;

@Repository
public class InterviewRepository {

    private final DynamoDbClient dynamoDbClient;
    private static final String TABLE_NAME = "Interviews";

    public InterviewRepository(DynamoDbClient dynamoDbClient) {
        this.dynamoDbClient = dynamoDbClient;
    }

    public Interview save(Interview interview) {
        Map<String, AttributeValue> item = Map.of(
                "interviewId", AttributeValue.fromS(interview.getInterviewId()),
                "recruiterId", AttributeValue.fromS(interview.getRecruiterId()),
                "interviewType", AttributeValue.fromS(interview.getInterviewType()),
                "durationInMinutes", AttributeValue.fromN(
                        String.valueOf(interview.getDurationInMinutes())
                ),
                "platform", AttributeValue.fromS(interview.getPlatform().name()),
                "status", AttributeValue.fromS(interview.getStatus().name()),
                "createdAt", AttributeValue.fromS(interview.getCreatedAt().toString())
        );


        dynamoDbClient.putItem(b -> b.tableName(TABLE_NAME).item(item));
        return interview;
    }

    public Optional<Interview> findById(String interviewId) {
        GetItemResponse response = dynamoDbClient.getItem(b -> b
                .tableName(TABLE_NAME)
                .key(Map.of(
                        "interviewId", AttributeValue.fromS(interviewId)
                )));

        if (!response.hasItem()) {
            return Optional.empty();
        }

        return Optional.of(mapToInterview(response.item()));
    }

    private Interview mapToInterview(Map<String, AttributeValue> item) {
        return Interview.builder()
                .interviewId(item.get("interviewId").s())
                .recruiterId(item.get("recruiterId").s())
                .interviewType(item.get("interviewType").s())
                .durationInMinutes(Integer.parseInt(item.get("durationInMinutes").n()))
                .platform(InterviewPlatform.valueOf(item.get("platform").s()))
                .status(InterviewStatus.valueOf(item.get("status").s()))
                .createdAt(Instant.parse(item.get("createdAt").s()))
                .build();
    }

    public Collection<Interview> findAll() {

        ScanRequest scanRequest = ScanRequest.builder()
                .tableName(TABLE_NAME)
                .build();

        ScanResponse response = dynamoDbClient.scan(scanRequest);

        List<Interview> interviews = new ArrayList<>();

        for (Map<String, AttributeValue> item : response.items()) {
            interviews.add(mapToInterview(item));
        }

        return interviews;
    }
}

