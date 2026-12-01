# Say Hello

## Overview
Returns a fixed greeting message. This is the extension's one business-facing request — it takes no
input and always returns the same text.

## Request Details
- **Area**: Greeting
- **Type**: QUERY_SYSTEM

## Input Parameters
None.

## Output Parameters
| Parameter | Type | Description |
|---|---|---|
| Message | Text | Always `"Welcome to Krista"`. |

## Example
**Input**: *(none)*
**Output**: `Message="Welcome to Krista"`

## Error Handling
- This request has no failure path — it performs no external call and has no inputs to validate.
