package org.example.grpcclient.service;

import com.example.grpc.lib.GreetingRequest;
import com.example.grpc.lib.GreetingResponse;
import com.example.grpc.lib.GreetingServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class GrpcClientService {
    // application.properties에 설정한 "greeting-service"라는 이름의 gRPC 클라이언트 스텁을 주입받습니다.
    // GreetingServiceBlockingStub은 동기 호출을 위한 스텁입니다.
    @GrpcClient("greeting-service")
    private GreetingServiceGrpc.GreetingServiceBlockingStub greetingStub;

    public String receiveGreeting(String name) {
        System.out.println(name + " 님을 서버로 전송합니다.");

        // 1. 요청 객체 생성
        GreetingRequest request = GreetingRequest.newBuilder()
                .setName(name)
                .build();

        // 2. gRPC 서버의 greet 메서드를 동기적으로 호출하고 응답을 받음
        GreetingResponse response = greetingStub.greet(request);

        // 3. 응답 메시지 반환
        return response.getGreeting();
    }
}
