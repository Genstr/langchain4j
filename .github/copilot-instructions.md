# Copilot Instructions for langchain4j

Purpose: Cache concise, actionable project knowledge so the assistant can answer and implement faster without re-scanning the entire repository each time.

## 1. High-Level Overview
langchain4j is a large multi-module Maven (Java + Kotlin) monorepo providing a unified abstraction layer and tooling around LLMs, embeddings, vector/embedding stores, document loading/parsing/transforming, agents, RAG, web search, code execution engines, etc. The root module (`langchain4j-aggregator`) is a pure aggregator POM listing all submodules. Core reusable APIs live in `langchain4j-core`; higher-level conveniences in `langchain4j`; provider- / store-specific integrations live in their own `langchain4j-*` modules or nested category folders.

Categories (from root `pom.xml`):
- Core & shared: `langchain4j-core`, `langchain4j-test`, `langchain4j`, `langchain4j-kotlin`, `langchain4j-easy-rag`, `langchain4j-mcp`, experimental modules.
- HTTP client abstraction: `langchain4j-http-client`, plus `http-clients/langchain4j-http-client-jdk`.
- Model providers: e.g. `langchain4j-open-ai`, `langchain4j-open-ai-official`, `langchain4j-anthropic`, `langchain4j-mistral-ai`, `langchain4j-google-ai-gemini`, `langchain4j-vertex-ai`, `langchain4j-workers-ai`, etc.
- Embedding / vector stores: `langchain4j-pinecone`, `langchain4j-milvus`, `langchain4j-pgvector`, `langchain4j-chroma`, `langchain4j-opensearch`, `langchain4j-azure-ai-search`, etc.
- Document ingestion: under `document-loaders`, `document-parsers`, `document-transformers`.
- Code execution engines: under `code-execution-engines`.
- Web search engines: under `web-search-engines`.
- Filter parsers: under `embedding-store-filter-parsers`.
- Integration tests: aggregated under `integration-tests` (submodules dedicated to framework/runtime integration scenarios).

A JDK 17 baseline is enforced (`<java.version>17</java.version>` in parent). A JDK 21+ profile (`jdk21`) adds the optional `langchain4j-jlama` module.

## 2. Build & Tooling
- Build system: Maven Wrapper (`mvnw` / `mvnw.cmd`). Use it; do not require a globally installed Maven.
- Parent POM: `langchain4j-parent/pom.xml` centralizes dependency versions via `<dependencyManagement>` and plugin versions via `<pluginManagement>`.
- Kotlin: Enabled via `kotlin-maven-plugin` (compiler args: `-Werror`, explicit API & strict nullability). Mixed Java/Kotlin sources per module.
- Formatting: Spotless plugin present but only runs when the `spotless` profile is explicitly activated (`-Pspotless`).
- Static / style refactors: OpenRewrite profile (`-Popenrewrite`).
- Incremental builds: gitflow-incremental-builder extension present (disabled by property `gib.disable=true` set in aggregator root pom). Leave property intact unless intentionally optimizing CI.
- Android plugin present but effectively limited to lint phases where configured.
- Lombok: Still used in parts of the codebase; migration planned (see comment in compiler plugin). When adding new code prefer plain Java/Kotlin without Lombok unless consistent with surrounding file.

## 3. Test Strategy
- Unit tests: Run by Surefire during `test` phase (classes *Test.java / *Tests.java).
- Integration tests: Run by Failsafe during `integration-test` + `verify` phases (classes ending in *IT.java / *IT.kt).
- Conditional external tests: Many integration tests are annotated with `@EnabledIfEnvironmentVariable` to require provider credentials (API keys) or service endpoints. If absent, they are skipped (not failures). This allows a clean `verify` with only internal tests.
- Test frameworks & libs: JUnit 5 (Jupiter), AssertJ, Mockito, Testcontainers (for store integrations), WireMock, Kotlin coroutines test libs, Kotest assertion modules, Awaitility.
- Test logging: Tinylog used with `tinylog.level=debug` for tests (set via system properties in surefire/failsafe configuration).

## 4. Common Environment Variables (non-exhaustive)
Presence of these enables additional integration tests; absence means skip (acceptable for local quick builds):
OPENAI_API_KEY, ANTHROPIC_API_KEY, MISTRAL_AI_API_KEY, DEEPSEEK_API_KEY, GOOGLE_API_KEY, GOOGLE_SEARCH_ENGINE_ID,
GITHUB_TOKEN, AWS_SECRET_ACCESS_KEY (+ likely AWS_ACCESS_KEY_ID), PINECONE_API_KEY, MILVUS_API_KEY,
VESPA_URL, VESPA_KEY_PATH, VESPA_CERT_PATH, JINA_API_KEY, OVHAI_AI_API_KEY, WATSONX_API_KEY, WATSONX_PROJECT_ID, WATSONX_URL,
TAVILY_API_KEY, SEARCHAPI_API_KEY, WORKERS_AI_API_KEY, RAPID_API_KEY, TABLESTORE_ENDPOINT, COUCHBASE_CLUSTER_URL,
AZURE_STORAGE_ACCOUNT_NAME, TENCENT_SECRET_KEY, MILVUS_API_KEY, VOYAGE_API_KEY.
Tip: Only set what you need when developing a specific integration to keep builds fast.

## 5. Typical Build Commands
(Fast feedback first; expand only as needed.)
1. Compile + unit tests only:
   Windows: `mvnw.cmd -T 1C clean test`
   *Skips integration tests (Failsafe) stage.*
2. Full build (unit + integration tests; external tests auto-skip if no env vars):
   `mvnw.cmd -T 1C clean verify`
3. Install artifacts to local repo:
   `mvnw.cmd -T 1C clean install`
4. Skip all tests (avoid unless necessary):
   `mvnw.cmd -T 1C -DskipTests clean install`
5. Run a single module fast:
   `mvnw.cmd -pl langchain4j-open-ai -am clean test`
6. Activate JDK21-only module (on JDK 21+ automatically) – no manual profile flag needed; just run build with JDK 21.
7. Apply formatting (only changed files relative to origin/main due to ratchet):
   `mvnw.cmd -Pspotless spotless:apply`
8. OpenRewrite refactors:
   `mvnw.cmd -Popenrewrite -Dspotless.check.skip=true org.openrewrite.maven:rewrite-maven-plugin:run`
9. Aggregate Javadocs:
   `mvnw.cmd javadoc:aggregate` (from aggregator root; integration-tests module excluded via configuration).

## 6. Adding / Modifying Modules
- Follow naming convention `langchain4j-<provider>` or logical folder categorization (e.g., `document-loaders/...`).
- Add new module entry to root `pom.xml <modules>` in the correct category section (keep grouping comments for readability).
- Put shared abstractions in `langchain4j-core`; keep provider-specific logic isolated.
- If adding dependencies, prefer managed versions (check parent POM first). Only add explicit versions if not already managed; consider updating parent POM `<dependencyManagement>` instead of scattering versions.
- Keep APIs minimal and consistent with existing interfaces; mimic patterns from similar provider modules.
- Update documentation site (./docs) and examples separately if required.

## 7. Coding Conventions & Quality Gates
- Java 17 language level; prefer records where appropriate (if project already uses them) but remain consistent with existing style.
- Kotlin explicit API mode: new public/protected declarations require explicit visibility and types.
- Fail the build on Kotlin warnings (`-Werror`) – keep code warning free.
- Use constructor injection / immutable objects where possible; avoid static state except for simple constants.
- Tests hitting external services must be opt-in via env vars; never hardcode secrets.
- Prefer interfaces + builder patterns already established (see model and embedding client builders) over ad-hoc factory methods.

## 8. Test Authoring Guidelines
- Unit test naming: `*Test` (fast, no external calls). Avoid network I/O; use WireMock/Testcontainers mock services if needed.
- Integration test naming: `*IT` for anything invoking real external APIs or long-running containers.
- Gate external tests with `@EnabledIfEnvironmentVariable` so they skip cleanly on CI variants lacking credentials.
- Reuse helpers in `langchain4j-test` when possible; search there before re-implementing utilities.
- Keep assertions fluent (AssertJ) or, for Kotlin, assertk/kotest libs as already used.

## 9. Dependency & Plugin Notes
- Dependency versions centralized (jackson, slf4j, okhttp, junit, mockito, testcontainers, etc.) – NEVER override casually in child modules.
- Logging: Tinylog (tests) and SLF4J façade; do not introduce another logging backend.
- Coverage: Jacoco plugin available; consider binding to verify if adding coverage gates.
- Flatten plugin removes build/repository sections on publish – do not rely on dynamic repository injection inside child modules.

## 10. Performance Tips
- Use `-T 1C` (one thread per core) for parallel module builds.
- Limit build scope while iterating: `-pl <module> -am`.
- Avoid activating optional profiles unless needed (spotless/openrewrite) to reduce overhead.

## 11. When Generating Code (Assistant-Specific)
- Ask: Which module logically owns the change? (core abstraction vs provider-specific vs test support.)
- Do not duplicate existing abstractions; search for similar patterns first (e.g., builder styles, interface names like XxxChatModel, XxxEmbeddingModel, XxxEmbeddingStore).
- Keep naming consistent: `XxxChatModel`, `XxxEmbeddingModel`, `XxxEmbeddingStore`, `XxxAiService`, etc.
- Public APIs must include Javadoc/KDoc summary; internal utilities can be package-private (Java) / internal (Kotlin).
- Prefer adding tests alongside new code (fast unit test + optional integration test gated by env var).

## 12. Common Pitfalls
- Missing env vars → many integration tests silently skip (not failures) – this is expected.
- Introducing unmanaged dependency versions → version drift & convergence failures (enforced by enforcer rules).
- Forgetting *IT suffix → integration test will run under Surefire (slower, might timeout) instead of Failsafe.
- Adding Lombok to new code → avoid; migration away is planned.
- Formatting drift → run Spotless before committing if profile used in CI context.

## 13. Quick Triage Checklist Before PR
- `mvnw.cmd -T 1C clean verify` passes (with skipped externals acceptable).
- No new warnings (Kotlin) / compilation errors.
- Spotless formatting applied if you modified POM structure or formatting-sensitive areas.
- New dependencies centralized if applicable.
- Sensitive values pulled from `System.getenv` only.

## 14. Generating / Updating Docs
- Edit under `docs/docs/...` (Docusaurus). Run local docs site as described in that folder (Node + yarn/npm). Not required for most code changes but keep examples in sync.

## 15. Assistant Response Heuristics
When asked to:
- "Add provider X": scaffold new module, update aggregator `<modules>`, mirror existing provider module structure.
- "Add embedding store Y": follow patterns in existing store modules (builder, config POJO, implementation, tests gated by env vars, optional Testcontainers usage).
- "Add new tool/agent component": Check `langchain4j-core` for analogous interface; extend there if broadly useful.
- "Write example": Place in appropriate docs or refer to `langchain4j-examples` (separate repo; do not create here unless explicitly requested).

## 16. Security & Secrets
- Never log or commit API keys. Use environment variables only.
- Avoid adding test code that would accidentally exfiltrate keys via error messages.

## 17. Compatibility
- Maintain Java 17 compatibility in shared/core modules.
- If using newer JDK APIs, guard with multi-release considerations or restrict to JDK21-only profile module.

## 18. Mandatory Windows Command Rule
- When providing Windows (cmd.exe) terminal commands, DO NOT chain commands with `&&` or `&`.
- Provide each command on its own line (e.g., in a fenced code block) so they can be executed independently in order.
- If sequencing is required, number or comment the lines instead of chaining.
- Rationale: Prevent failures in environments/panels that treat `&&` specially or where partial parsing causes lifecycle phase errors.

---
This file should be updated whenever: new provider/store modules are added, build/test conventions change, or major dependency management strategy shifts.
