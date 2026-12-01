# Test Connection

## Overview
Confirms the extension itself is loaded and responding. Since HelloWorldExt3 has no external system
to reach, this check never fails under normal operation.

## Request Details
- **Area**: Setup
- **Type**: QUERY_SYSTEM

## Input Parameters
None.

## Output Parameters
| Parameter | Type | Description |
|---|---|---|
| Success | Boolean | Always `true`. |
| Message | Text | A human-readable confirmation message. |

## Example
**Input**: *(none)*
**Output**: `Success=true`, `Message="No external system to connect to; this extension is self-contained."`

## Error Handling
- This request has no failure path — there is no external dependency that could cause it to fail.
