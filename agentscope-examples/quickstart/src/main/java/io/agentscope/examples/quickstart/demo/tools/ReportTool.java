package io.agentscope.examples.quickstart.demo.tools;

import cn.hutool.core.util.StrUtil;
import io.agentscope.core.ReActAgent;
import io.agentscope.core.message.ContentBlock;
import io.agentscope.core.message.TextBlock;
import io.agentscope.core.tool.Tool;
import io.agentscope.core.tool.ToolParam;
import io.agentscope.core.tool.file.FileToolUtils;
import io.agentscope.core.tool.file.ReadFileTool;
import io.agentscope.examples.quickstart.demo.utils.AgentUtils;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

public class ReportTool {

    private static final String NONE = "NONE";

    ReActAgent agent = AgentUtils.buildAgent("报表", "你是一名报表管理专家。负责帮用户查询报表、从报表内容中整理汇总用户需要的结果数据等任务。");



    @Tool(description = "从报表清单里面选择合适的报表")
    public String choiceRepo(
            @ToolParam(name = "report_list", description = "报表清单") List<String> reportList,
            @ToolParam(name = "query", description = "搜索词") String query
    ) {
        String reportPath = AgentUtils.callBlock(agent, StrUtil.format(
                "用户需要查询报表，请从这些报表清单中查询符合用户需求的报表。\n\n" +
                        "报表清单：\n{}\n\n" +
                        "用户查询要求：{}\n\n" +
                        "返回结果：直接返回报表清单中的一条记录即可，不要做其他任何解释；如果没有符合条件的记录，返回字符串'{}'\n\n" +
                        "请严格按上述[返回结果]要求返回，不要添加任务无关的回答！",
                StrUtil.join("\n", reportList),
                query,
                NONE)

        );
        if(NONE.equals(reportPath)){
            System.out.println("沒有符合條件的报表");
            return null;
        }
        return reportPath;
    }

    @Tool(description = "从报表文件内检索记录并整理出结果")
    public String readAndOrganize(
            @ToolParam(name = "read_and_organize", description = "报表文件路径") String reportFilePath,
            @ToolParam(name = "query", description = "搜索词") String query
    ) {
        String reportContent = new ReadFileTool().viewTextFile(reportFilePath, null).block().getOutput().stream()
                .filter(block -> block instanceof TextBlock)
                .map(block -> ((TextBlock) block).getText())
                .collect(Collectors.joining("\n"));
        String reportPath = AgentUtils.callBlock(agent, StrUtil.format(
                "用户需要查询报表内容，请从以下报表内容中检索出用户需要的数据，如果需要将 并整理出结果。\n\n" +
                        "报表内容：\n{}\n\n" +
                        "用户查询要求：{}\n\n" +
                        "返回结果：\n" +
                        "\t如果结果只有一条数据，以文字的形式返回即可；\n" +
                        "\t如果结果有多条数据，则以表格的形式返回结果；\n" +
                        "\t如果没有结果，则返回文字“没有查询到您需要的数据”\n" +
                        "请严格按上述[返回结果]要求返回，不要添加任务无关的回答！",
                reportContent,
                query)

        );
        if(NONE.equals(reportPath)){
            System.out.println("沒有符合條件的报表");
            return null;
        }
        return reportPath;
    }

}
