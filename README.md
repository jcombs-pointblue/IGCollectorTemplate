# IGCollectorTemplate

A starting point for writing a custom NetIQ/OpenText Identity Governance (IG) collector. It provides the DaaS service class, a stub collector and sample collector templates; you fill in the code that talks to your application. Last updated in January 2026.

## How it works

IG's Data Access as a Service (DaaS) layer loads the service class named in a collector template and calls it to test the connection and collect data in chunks.

| Class | Role |
|---|---|
| `CollectionService` | Implements `IDaaSService` and `IDataSourceService`. Handles `setConfigData`, `serviceTest`, `viewTest` and `executeJSONChunkRequest`. Collectors are cached by continuation token between chunks, and cancel requests are supported. Credentials arrive from IG as `user:password` and are passed to the collector. `executeJSONRequest` throws "not implemented". |
| `Collector` | **The stub to fill in.** `testConnection()` and `shutdown()` are empty, `getChunkResults()` returns an empty array, and `hasMore()` always returns `false`. The page size is stored but ignored. |
| `ServiceParams` | Reads the service parameters: `search-class` and `server` (required), `port`, `trust-all-certs` (default true), `security-certificate`, `page-size-limit`, `read-timeout-secs` and `custom-query`. |

## Collector templates

`CollectorConfigTemplates/` holds two example templates to import into IG:

- `QueryAccount.json`: an `ACCOUNT` collector with an `account` view.
- `QueryPermission.json`: a `PERMISSION` collector with views for permissions, holders and the permission hierarchy.

Both include the Cloud Bridge option, host, port, user, password, certificate, batch size and session timeout parameters.

## Building

Open the IntelliJ module (`IGCollectorTemplate.iml`). It needs three jars, all found in the DaaS application on your IG server:

- `daas.jar` (the module references `daas-jar-4.3.0-37`)
- `slf4j-api`
- `jettison`

Build a JAR and deploy it into the DaaS application on the IG server.

## Notes

- Both templates set `"class"` to `com.pointbluetech.ida.ig.collector.CollectionService`. The class in this repo is `com.pointbluetech.ig.collector.CollectionService`. Fix one or the other before importing.
- `QueryAccount.json` is not valid JSON: the `port` description is missing its opening quote.
- `Collector.setCredentials()` and `CollectionService` **print the user name and password to `System.out`**. Remove this before using it anywhere real.
- `read-timeout-secs` defaults to 1 second when it isn't set.
