package org.example.grpcserver.service;

import com.example.grpc.lib.GreetingRequest;
import com.example.grpc.lib.GreetingResponse;
import com.example.grpc.lib.GreetingServiceGrpc;
import io.grpc.stub.StreamObserver;

@net.devh.boot.grpc.server.service.GrpcService
public class GrpcService extends GreetingServiceGrpc.GreetingServiceImplBase {
    @Override
    public void greet(GreetingRequest request, StreamObserver<GreetingResponse> responseObserver) {
        // 1. 요청에서 이름 가져오기
        String name = request.getName();
        System.out.println("서버가 받은 이름: " + name);

        // 2. 응답 메시지 생성
        String greetingMessage = "안녕하세요, " + name + "님!";
        GreetingResponse response = GreetingResponse.newBuilder()
                .setGreeting(greetingMessage)
                .build();

        // 3. 응답 전송
        responseObserver.onNext(response);

        // 4. 스트림 완료 처리
        responseObserver.onCompleted();
    }

}
