# HelloWorldExt3 — implementation plan

## Summary
A minimal, self-contained sample Krista extension. It connects to no external system
and exposes a single catalog request that returns the fixed greeting
**"Welcome to Krista"**. There is no backend API, no credentials, and no domain
object beyond the greeting text itself.

- **Extension**: `HelloWorldExt3` (`helloworldext3`), version `1.0.0`
- **Package**: `app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3`
- **Ecosystem / Domain**: `ZZZ Test Sandbox` / `ZZZ Delete Me` *(brand new — see placeholders below)*
- **Auth**: **NONE** — confirmed by the user (`authentication: "none"`); genuinely
  correct here since there is no external system to authenticate against.

## Domain reuse
`domain-catalog.json` reported `found: false` — this ecosystem/domain has never been
through the real catalog publish process, so there was nothing to check for reuse.
Both the area and the one request below are net-new; no entities are reused or
duplicated.

## Area: Greeting

| Request | Inputs | Output | External endpoint | Reused / New |
|---|---|---|---|---|
| Say Hello | *(none)* | `Text` — fixed message "Welcome to Krista" | none (no external system) | New |

No `@Entity` is defined: the output is a single ad-hoc scalar message, not a domain
object, so per the field-types guidance it is a plain `@Field.Text` output rather
than an `Entity(...)`.

## Authentication
Pattern: **NONE**. No Setup-tab secured connection fields, no `RequestAuthenticator`,
no Authentication tab. `TEST_CONNECTION` (if present at all) performs no outbound
call and trivially succeeds.

## Capabilities
- Entity search: no
- Webhooks / WAIT_FOR_EVENT: no
- MCP (`tool = true`): no
- Solutions tab: no
- File handling: no

## Placeholder IDs — must replace before deploy
- `ecosystem` (`ZZZ Test Sandbox`) and `domain` (`ZZZ Delete Me`) are **brand new** —
  Krista-registered `@Domain` id, `ecosystemId`, and `ecosystemVersion` do not exist
  yet. The build will mint stable placeholder UUIDs for these so the code compiles,
  but they **must be swapped for the real registered values** before this extension
  can bind or deploy in Krista Studio.

## Tests planned
- `SayHello` returns the fixed greeting text `"Welcome to Krista"` (happy path /
  only path — no inputs, no branching logic to cover).
