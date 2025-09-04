# LangChain4j Development Guidelines

## Table of Contents
1. [Project Overview](#project-overview)
2. [Architecture & Design Principles](#architecture--design-principles)
3. [Module Structure & Organization](#module-structure--organization)
4. [Code Standards & Conventions](#code-standards--conventions)
5. [Build & Dependency Management](#build--dependency-management)
6. [Testing Guidelines](#testing-guidelines)
7. [Documentation Standards](#documentation-standards)
8. [Integration Development](#integration-development)
9. [Release & Versioning](#release--versioning)
10. [Contributing Process](#contributing-process)

## Project Overview

LangChain4j is a comprehensive Java library for building LLM-powered applications. It provides unified APIs for various LLM providers and embedding stores, along with a complete toolbox for common AI patterns like RAG, agents, and chatbots.

### Key Goals
- **Unified APIs**: Single interface for multiple LLM providers and embedding stores
- **Comprehensive Toolbox**: Complete set of abstractions and implementations for AI applications
- **Java 17+ Compatibility**: Modern Java features and best practices
- **Extensibility**: Easy integration of new providers and stores

## Architecture & Design Principles

### Core Design Patterns

#### 1. Interface Segregation
- **Core Interfaces**: Define clear contracts in `langchain4j-core`
- **Provider Implementations**: Separate modules for each integration
- **Builder Pattern**: Consistent builder APIs across all implementations

#### 2. Service Provider Interface (SPI)
```java
// Example from OpenAI integration
public interface OpenAiClientBuilderFactory {
    OpenAiClient.Builder get();
}
```

#### 3. Unified Request/Response Models
- **Request Objects**: Standardized input models (e.g., `ChatRequest`, `EmbeddingRequest`)
- **Response Objects**: Consistent output models (e.g., `ChatResponse`, `EmbeddingResponse`)
- **Metadata Support**: Rich metadata for observability and debugging

#### 4. Streaming Support
- **Synchronous APIs**: Blocking operations for simple use cases
- **Asynchronous APIs**: Non-blocking operations with callbacks
- **Streaming APIs**: Real-time response streaming

### Core Abstractions

#### Language Models
```java
public interface ChatModel {
    ChatResponse chat(ChatRequest chatRequest);
    // ... streaming and async variants
}
```

#### Embedding Models
```java
public interface EmbeddingModel {
    EmbeddingResponse embed(EmbeddingRequest embeddingRequest);
}
```

#### Embedding Stores
```java
public interface EmbeddingStore<T> {
    String add(Embedding embedding);
    List<EmbeddingMatch<T>> findRelevant(Embedding referenceEmbedding, int maxResults);
}
```

#### Memory Management
```java
public interface ChatMemory {
    void add(ChatMessage message);
    List<ChatMessage> messages();
    void clear();
}
```

## Module Structure & Organization

### Module Hierarchy

```
langchain4j-aggregator/
├── langchain4j-parent/          # Parent POM with shared configuration
├── langchain4j-bom/             # Bill of Materials for dependency management
├── langchain4j-core/            # Core interfaces and abstractions
├── langchain4j/                 # Main aggregator module
├── langchain4j-test/            # Test utilities and base classes
├── langchain4j-kotlin/          # Kotlin extensions
├── langchain4j-easy-rag/        # Simplified RAG implementation
├── langchain4j-mcp/             # Model Context Protocol support
├── langchain4j-agentic/         # Agent framework
├── langchain4j-agentic-a2a/     # Agent-to-Agent communication
├── http-clients/                # HTTP client implementations
│   └── langchain4j-http-client-jdk/
├── model providers/             # LLM provider integrations
│   ├── langchain4j-open-ai/
│   ├── langchain4j-anthropic/
│   ├── langchain4j-azure-open-ai/
│   └── ... (15+ providers)
├── embedding stores/            # Vector database integrations
│   ├── langchain4j-pinecone/
│   ├── langchain4j-chroma/
│   ├── langchain4j-elasticsearch/
│   └── ... (15+ stores)
├── document-loaders/            # Document loading utilities
├── document-parsers/            # Document parsing utilities
├── document-transformers/       # Document transformation utilities
├── code-execution-engines/      # Code execution environments
├── web-search-engines/          # Web search integrations
├── embedding-store-filter-parsers/ # Filter parsing utilities
├── experimental/                # Experimental features
└── integration-tests/           # Integration test suites
```

### Module Naming Conventions

#### Core Modules
- `langchain4j-core`: Core interfaces and abstractions
- `langchain4j`: Main aggregator module
- `langchain4j-test`: Test utilities

#### Integration Modules
- **Model Providers**: `langchain4j-{provider-name}`
  - Examples: `langchain4j-open-ai`, `langchain4j-anthropic`
- **Embedding Stores**: `langchain4j-{store-name}`
  - Examples: `langchain4j-pinecone`, `langchain4j-chroma`
- **Utilities**: `langchain4j-{utility-type}-{implementation}`
  - Examples: `langchain4j-document-loader-selenium`

#### Specialized Modules
- **Frameworks**: `langchain4j-{framework}-integration`
- **Experimental**: `langchain4j-experimental-{feature}`
- **Agentic**: `langchain4j-agentic-{variant}`

## Code Standards & Conventions

### Java Standards

#### Language Version
- **Minimum Java Version**: Java 17
- **Target Version**: Java 17+ (with modern features)
- **Compatibility**: Maintain backward compatibility within major versions

#### Code Style
- **Formatter**: Palantir Java Format (via Spotless)
- **Indentation**: 4 spaces
- **Line Length**: Follow Palantir Java Format defaults
- **Imports**: Organized and unused imports removed

#### Naming Conventions
- **Classes**: PascalCase (e.g., `OpenAiChatModel`)
- **Interfaces**: PascalCase, descriptive (e.g., `ChatModel`, `EmbeddingStore`)
- **Methods**: camelCase (e.g., `chat()`, `embed()`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `DEFAULT_TIMEOUT`)
- **Packages**: lowercase with dots (e.g., `dev.langchain4j.model.openai`)

#### Annotations
- **@Nullable/@NonNull**: Use JSpecify annotations for null safety
- **@Experimental**: Mark experimental features
- **@Internal**: Mark internal APIs
- **@Deprecated**: Mark deprecated APIs with migration path

### Kotlin Standards

#### Code Style
- **Formatter**: Detekt with official Kotlin style
- **Null Safety**: Strict null safety with explicit nullable types
- **Coroutines**: Use for async operations when appropriate

#### Integration
- **Mixed Projects**: Java and Kotlin can coexist in same module
- **Interop**: Leverage Java-Kotlin interoperability
- **Extensions**: Provide Kotlin extensions for better ergonomics

### Dependency Management

#### Core Dependencies
```xml
<!-- Always include -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-core</artifactId>
</dependency>

<!-- JSON processing -->
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
</dependency>

<!-- HTTP client -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-http-client</artifactId>
</dependency>
```

#### Dependency Guidelines
- **Minimize Dependencies**: Avoid adding new dependencies unless absolutely necessary
- **Version Management**: Use BOM for version management
- **Scope Appropriately**: Use correct dependency scopes (compile, runtime, test)
- **Exclude Transitive**: Exclude conflicting transitive dependencies

#### Prohibited Dependencies
- **Lombok**: Avoid Lombok in new code, remove from existing code
- **Guava**: Use standard Java libraries when possible
- **Commons Lang**: Prefer Java 17+ built-in alternatives

## Build & Dependency Management

### Maven Configuration

#### Parent POM Structure
```xml
<parent>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-parent</artifactId>
    <version>1.4.0-beta10-SNAPSHOT</version>
</parent>
```

#### Module POM Structure
```xml
<artifactId>langchain4j-{provider-name}</artifactId>
<name>LangChain4j :: Integration :: {Provider Name}</name>
<description>Integration with {Provider Name}</description>
```

#### Build Plugins
- **Compiler**: Maven Compiler Plugin (Java 17)
- **Kotlin**: Kotlin Maven Plugin (for Kotlin modules)
- **Spotless**: Code formatting and linting
- **Detekt**: Kotlin static analysis
- **Jacoco**: Code coverage reporting
- **Dependency**: Dependency analysis

### Build Commands

#### Development
```bash
# Format code
make format

# Lint code
make lint

# Build project
make build

# Run tests
mvn clean test

# Run integration tests
mvn clean verify
```

#### Quality Checks
```bash
# Check code formatting
mvn -Pspotless spotless:check

# Apply code formatting
mvn -Pspotless spotless:apply

# Analyze dependencies
mvn dependency:analyze

# Check for unused dependencies
mvn dependency:analyze-only
```

### Version Management

#### Versioning Strategy
- **Format**: `{major}.{minor}.{patch}-{prerelease}`
- **Examples**: `1.4.0`, `1.4.0-beta10-SNAPSHOT`
- **SNAPSHOT**: Development versions
- **Release**: Stable versions

#### BOM Management
- **Centralized**: All versions managed in `langchain4j-bom`
- **Consistency**: Ensure compatible versions across modules
- **Updates**: Regular dependency updates with testing

## Testing Guidelines

### Test Structure

#### Unit Tests
- **Location**: `src/test/java`
- **Naming**: `{ClassName}Test.java`
- **Coverage**: Aim for 80%+ code coverage
- **Framework**: JUnit 5 + AssertJ + Mockito

#### Integration Tests
- **Location**: `src/test/java` (classes ending with `IT`)
- **Naming**: `{ClassName}IT.java`
- **Framework**: Testcontainers for external services
- **Scope**: Test real integrations with external APIs

#### Test Utilities
- **Base Classes**: Extend from `langchain4j-test` utilities
- **Mocking**: Use AI Mocks for external API testing
- **Fixtures**: Shared test data and configurations

### Test Categories

#### Model Provider Tests
```java
public class OpenAiChatModelTest {
    @Test
    void should_chat_successfully() {
        // Test successful chat completion
    }
    
    @Test
    void should_handle_errors_gracefully() {
        // Test error handling
    }
}
```

#### Embedding Store Tests
```java
public class PineconeEmbeddingStoreIT extends EmbeddingStoreWithFilteringIT {
    // Inherits comprehensive test suite
    // Implements provider-specific setup
}
```

#### Integration Tests
```java
public class OpenAiIntegrationTest {
    @Test
    void should_work_with_real_api() {
        // Test with real OpenAI API (requires API key)
    }
}
```

### Testing Best Practices

#### Test Data
- **Fixtures**: Use consistent test data
- **Mocking**: Mock external dependencies
- **Isolation**: Tests should be independent
- **Cleanup**: Clean up resources after tests

#### Assertions
- **Descriptive**: Use descriptive assertion messages
- **Comprehensive**: Test both positive and negative cases
- **Edge Cases**: Test boundary conditions and error cases

#### Performance
- **Timeouts**: Set appropriate timeouts for integration tests
- **Parallel**: Run tests in parallel when possible
- **Resource Management**: Efficiently manage test resources

## Documentation Standards

### Code Documentation

#### Javadoc Requirements
- **Public APIs**: All public classes and methods must have Javadoc
- **Parameters**: Document all parameters with `@param`
- **Returns**: Document return values with `@return`
- **Exceptions**: Document thrown exceptions with `@throws`
- **Examples**: Include usage examples where helpful

#### Javadoc Style
```java
/**
 * Represents a language model that has a chat API.
 * 
 * <p>This interface provides a unified way to interact with various
 * language model providers through a consistent API.</p>
 *
 * @param <T> The type of the chat request
 * @see StreamingChatModel for streaming capabilities
 * @since 1.0.0
 */
public interface ChatModel {
    
    /**
     * Sends a chat request to the language model.
     *
     * @param chatRequest the chat request containing messages and parameters
     * @return the chat response from the model
     * @throws LangChain4jException if the request fails
     */
    ChatResponse chat(ChatRequest chatRequest);
}
```

### User Documentation

#### Documentation Structure
- **Getting Started**: Quick start guide
- **Tutorials**: Step-by-step tutorials
- **API Reference**: Complete API documentation
- **Integration Guides**: Provider-specific guides
- **Examples**: Code examples and use cases

#### Documentation Format
- **Platform**: Docusaurus for user documentation
- **Format**: Markdown with MDX support
- **Structure**: Organized by feature and integration
- **Examples**: Include runnable code examples

#### Documentation Maintenance
- **Accuracy**: Keep documentation in sync with code
- **Completeness**: Document all public APIs
- **Examples**: Provide practical examples
- **Updates**: Update documentation with code changes

## Integration Development

### New Model Provider Integration

#### 1. Module Structure
```
langchain4j-{provider}/
├── pom.xml
├── src/main/java/
│   └── dev/langchain4j/model/{provider}/
│       ├── {Provider}ChatModel.java
│       ├── {Provider}StreamingChatModel.java
│       ├── {Provider}EmbeddingModel.java
│       ├── {Provider}LanguageModel.java
│       ├── internal/
│       │   ├── {Provider}Client.java
│       │   ├── {Provider}Api.java
│       │   └── request/response models
│       └── spi/
│           └── {Provider}ModelBuilderFactory.java
└── src/test/java/
    ├── {Provider}ChatModelTest.java
    ├── {Provider}EmbeddingModelTest.java
    └── {Provider}IntegrationTest.java
```

#### 2. Implementation Steps
1. **Create Module**: Set up Maven module structure
2. **Implement Client**: Create HTTP client for provider API
3. **Implement Models**: Create model implementations
4. **Add Tests**: Write comprehensive tests
5. **Update BOM**: Add module to Bill of Materials
6. **Documentation**: Add integration documentation
7. **Examples**: Create usage examples

#### 3. Client Implementation Pattern
```java
public abstract class {Provider}Client {
    public abstract SyncOrAsyncOrStreaming<ChatCompletionResponse> 
        chatCompletion(ChatCompletionRequest request);
    
    public static Builder builder() {
        for ({Provider}ClientBuilderFactory factory : 
             ServiceHelper.loadFactories({Provider}ClientBuilderFactory.class)) {
            return factory.get();
        }
        return Default{Provider}Client.builder();
    }
    
    public abstract static class Builder {
        public abstract Builder apiKey(String apiKey);
        public abstract Builder baseUrl(String baseUrl);
        public abstract {Provider}Client build();
    }
}
```

#### 4. Model Implementation Pattern
```java
public class {Provider}ChatModel implements ChatModel {
    private final {Provider}Client client;
    private final {Provider}ChatRequestParameters defaultParameters;
    
    public {Provider}ChatModel({Provider}Client client, 
                               {Provider}ChatRequestParameters defaultParameters) {
        this.client = client;
        this.defaultParameters = defaultParameters;
    }
    
    @Override
    public ChatResponse doChat(ChatRequest chatRequest) {
        // Convert to provider-specific request
        // Call provider API
        // Convert response back to standard format
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        // Builder implementation
    }
}
```

### New Embedding Store Integration

#### 1. Module Structure
```
langchain4j-{store}/
├── pom.xml
├── src/main/java/
│   └── dev/langchain4j/store/embedding/{store}/
│       ├── {Store}EmbeddingStore.java
│       ├── internal/
│       │   ├── {Store}Client.java
│       │   └── request/response models
│       └── spi/
│           └── {Store}EmbeddingStoreBuilderFactory.java
└── src/test/java/
    ├── {Store}EmbeddingStoreIT.java
    └── {Store}EmbeddingStoreRemovalIT.java
```

#### 2. Implementation Requirements
- **Extend Test Suites**: Extend from `EmbeddingStoreWithFilteringIT` or `EmbeddingStoreIT`
- **Support Filtering**: Implement metadata filtering if supported
- **Support Removal**: Implement embedding removal if supported
- **Backward Compatibility**: Ensure data compatibility across versions

#### 3. Test Implementation
```java
public class {Store}EmbeddingStoreIT extends EmbeddingStoreWithFilteringIT {
    
    @Override
    protected EmbeddingStore<TextSegment> embeddingStore() {
        return {Store}EmbeddingStore.builder()
            .connectionString("test-connection")
            .build();
    }
    
    @Override
    protected void clearStore() {
        // Clear the embedding store
    }
}
```

### Integration Best Practices

#### API Design
- **Consistency**: Follow established patterns from existing integrations
- **Error Handling**: Implement comprehensive error handling
- **Retry Logic**: Add retry logic for transient failures
- **Rate Limiting**: Respect provider rate limits

#### Configuration
- **Builder Pattern**: Use builder pattern for configuration
- **Validation**: Validate configuration parameters
- **Defaults**: Provide sensible defaults
- **Documentation**: Document all configuration options

#### Testing
- **Unit Tests**: Test all public methods
- **Integration Tests**: Test with real APIs when possible
- **Mock Tests**: Use mocks for external dependencies
- **Error Tests**: Test error conditions and edge cases

## Release & Versioning

### Release Process

#### 1. Pre-Release
- **Code Freeze**: Stop accepting new features
- **Testing**: Run full test suite
- **Documentation**: Update documentation
- **Examples**: Update examples repository

#### 2. Release
- **Version Bump**: Update version numbers
- **Changelog**: Update release notes
- **Build**: Build and test release artifacts
- **Publish**: Publish to Maven Central

#### 3. Post-Release
- **Announcement**: Announce release
- **Documentation**: Update documentation site
- **Examples**: Update examples with new version

### Versioning Strategy

#### Semantic Versioning
- **Major**: Breaking changes
- **Minor**: New features, backward compatible
- **Patch**: Bug fixes, backward compatible
- **Prerelease**: Alpha, beta, RC versions

#### Version Examples
- `1.4.0`: Stable release
- `1.4.0-beta10-SNAPSHOT`: Development version
- `1.4.1`: Patch release

### Backward Compatibility

#### Compatibility Rules
- **Major Versions**: May include breaking changes
- **Minor Versions**: Must be backward compatible
- **Patch Versions**: Must be backward compatible
- **Deprecation**: Mark deprecated APIs, remove in next major version

#### Migration Guidelines
- **Deprecation Period**: Provide migration period for deprecated APIs
- **Migration Guides**: Provide clear migration instructions
- **Tooling**: Provide migration tools when possible

## Contributing Process

### Getting Started

#### 1. Setup
- **Fork Repository**: Fork the main repository
- **Clone**: Clone your fork locally
- **Setup Environment**: Install Java 17+, Maven, Node.js
- **Build**: Run `make build` to ensure everything works

#### 2. Development
- **Create Branch**: Create feature branch from main
- **Make Changes**: Implement your changes
- **Test**: Run tests and ensure they pass
- **Format**: Run `make format` to format code
- **Lint**: Run `make lint` to check code style

#### 3. Submission
- **Draft PR**: Create draft pull request
- **Fill Template**: Complete PR template
- **Review**: Address review feedback
- **Finalize**: Mark PR as ready for review

### Contribution Guidelines

#### Code Quality
- **Standards**: Follow established code standards
- **Testing**: Include comprehensive tests
- **Documentation**: Update documentation as needed
- **Examples**: Add examples for new features

#### Pull Request Process
- **Small Changes**: Keep PRs focused and small
- **No Refactoring**: Don't mix refactoring with feature changes
- **No Formatting**: Don't reformat existing code
- **Template**: Fill out PR template completely

#### Review Process
- **Automated Checks**: All automated checks must pass
- **Manual Review**: Maintainer review required
- **Iteration**: Address feedback iteratively
- **Approval**: Maintainer approval required for merge

### Issue Management

#### Issue Types
- **Bug Reports**: Use bug report template
- **Feature Requests**: Use feature request template
- **Questions**: Use question template
- **Documentation**: Use documentation template

#### Priority Levels
- **P1**: Critical bugs, security issues
- **P2**: Important features, significant bugs
- **P3**: Nice-to-have features, minor bugs
- **P4**: Future considerations, enhancements

#### Issue Lifecycle
1. **Created**: Issue created with template
2. **Triaged**: Issue assigned priority and labels
3. **Assigned**: Issue assigned to contributor
4. **In Progress**: Work started on issue
5. **Review**: PR created and under review
6. **Closed**: Issue resolved and closed

### Community Guidelines

#### Communication
- **Respectful**: Be respectful and professional
- **Constructive**: Provide constructive feedback
- **Inclusive**: Welcome contributors of all backgrounds
- **Helpful**: Help others learn and grow

#### Code of Conduct
- **Follow**: Follow the project's code of conduct
- **Report**: Report violations to maintainers
- **Enforce**: Maintainers will enforce the code of conduct

#### Recognition
- **Contributors**: All contributors are recognized
- **Maintainers**: Long-term contributors may become maintainers
- **Community**: Build a strong, supportive community

---

## Conclusion

These guidelines provide a comprehensive framework for developing and contributing to LangChain4j. They ensure consistency, quality, and maintainability across the entire project. By following these guidelines, contributors can help build a robust, extensible, and user-friendly library for Java-based AI applications.

For questions or clarifications about these guidelines, please open an issue or reach out to the maintainers through the project's communication channels.
