package io.agentscope.examples.quickstart.demo;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.message.Msg;
import io.agentscope.core.model.OpenAIChatModel;
import io.agentscope.examples.quickstart.ExampleUtils;

import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException {
        ReActAgent agent =
                ReActAgent.builder()
                        .name("Test")
                        .sysPrompt("你是一个名为小达的助手")
                        .model(OpenAIChatModel.builder()
//                                .apiKey(ExampleUtils.getOpenAIApiKey())
                                .apiKey("sk-5d6811960eb7582a3e2787a70486d784")
                                .baseUrl("https://apis.iflow.cn/v1")
                                .modelName("Qwen3-Max")
                                .build()
                        )
                        .build();
        Msg block = agent.call(Msg.builder()
                        .textContent("现在几点了？")
                        .build())
                .block();
        System.out.println(block.getTextContent());
    }



}
