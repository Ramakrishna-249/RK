# Defect report

## Observations from the screenshot

| ID | Category | Observation | Expected |
|---|---|---|---|
| UI01 | UI | Heading reads New Registratio | Complete New Registration heading |
| UI02 | UI / security | Confirm Password is visible | Mask password characters |
| UI03 | UI | Name input is wider than other text fields | Consistent widths |
| UI04 | UI | CAPTCHA appears faint and difficult to read | Legible verification challenge |
| F01 | Functional candidate | Email is blank | Validate required email on submission |
| F02 | Functional candidate | Verification contains a letter despite numeric instruction | Reject incorrect verification |
| F03 | Functional candidate | User ID contains special characters | Validate against documented rules |
| U01 | Usability | Required fields are not clearly marked | Mark mandatory fields |

## Intentional defects in the local demonstration

The HTML is a recreation, not the original website. Tests reproduce seeded defects: blank fields, invalid email, mismatched passwords, invalid verification, incomplete title, exposed confirmation password, inconsistent widths, missing username placeholder and narrow viewport overflow. A passing reproduction test means the defect exists, not that the application is correct.

## Further testing required on the original website

- Functional: submit invalid data and check actual messages and Register behavior.
- Usability: check keyboard navigation, tab order and error feedback.
- Compatibility: test Chrome, Firefox, Edge and mobile browsers.
- Performance: measure loading and registration response times against agreed limits.

A screenshot alone cannot establish runtime behavior, broken links or performance. Login and Forgot Password are not shown. No real registration service is implemented in this demo.
