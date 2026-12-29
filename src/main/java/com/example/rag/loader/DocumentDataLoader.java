package com.example.rag.loader;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor(onConstructor_ =  @Autowired)
@ConditionalOnProperty(name = "load.pdf.enabled", havingValue = "true")
public class DocumentDataLoader {
    private final VectorStore vectorStore;
    @Value("classpath:Leave-Guidelines.pdf")
    private final Resource policyFile;

    @PostConstruct
    public void loadPDF() {
        var documentReader = new TikaDocumentReader(policyFile);
        List<Document> documents = documentReader.get();    //returns 1 doc
        var textSplitter = TokenTextSplitter.builder()
                .withChunkSize(100)     //every document will be of 100 token size
                .withMaxNumChunks(400)  //any document should not have a text that exceeds 400 tokens
                .build();
        vectorStore.add(textSplitter.split(documents));     // We're splitting the doc to reduce token consumption
    }
}
