# Health Check

## Overview
Reports the extension's JVM heap usage. Since HelloWorldExt3 has no external system to reach, this
check only reports on the extension process itself.

## Request Details
- **Area**: Setup
- **Type**: CHANGE_SYSTEM

## Input Parameters
None.

## Output Parameters
| Parameter | Type | Description |
|---|---|---|
| Is Healthy | Boolean | Always `true`. |
| Heap Used MB | Number | Current JVM heap usage, in megabytes. |
| Details | Text | A short status string (`"OK"`). |

## Example
**Input**: *(none)*
**Output**: `Is Healthy=true`, `Heap Used MB=128.0`, `Details="OK"`

## Error Handling
- This request has no failure path — there is no external dependency that could cause it to fail.
