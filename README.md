# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.10/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.10/maven-plugin/build-image.html)
* [Qdrant Vector Database](https://docs.spring.io/spring-ai/reference/api/vectordbs/qdrant.html)
* [Ollama](https://docs.spring.io/spring-ai/reference/api/chat/ollama-chat.html)
* [Tika Document Reader](https://docs.spring.io/spring-ai/reference/api/etl-pipeline.html#_tika_docx_pptx_html)
* [Mistral AI](https://docs.spring.io/spring-ai/reference/api/chat/mistralai-chat.html)
* [Spring Web](https://docs.spring.io/spring-boot/3.5.10/reference/web/servlet.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)

### Usage Notes
Install Ollama to your local system, and pull mistral & mxbai-embed-large images.
For RAG pipeline, a dummy document needs to be fed. Here, I used the company leave guideline policy document to index to vector db.

A sample code for file based simple vector db is also demonstrated by generating the embeddings and storing in a file. Refer `newproducts.json`


### Pre-requisites:
1. Spring AI (powered by Ollama)
2. Vector DB (powered by Qdrant) -> to store embeddings
3. Apache Tika -> document reader, chunker
4. H2 (In-memory DB) -> used as chat memory
5. Redis / Qdrant -> for semantic caching 