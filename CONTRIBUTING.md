# Contributing

Thanks for considering a contribution!

## Before opening a pull request
1. Search existing issues to avoid duplicate work.
2. For larger changes, open an issue first to discuss the design.
3. Keep public APIs small and document their behavior.
4. Add or update tests where practical.
5. Run `gradle :toolkit:testDebugUnitTest :app:assembleDebug` locally.

## Pull request checklist
- [ ] The change has a clear purpose and description.
- [ ] Existing behavior is preserved unless the change is intentional.
- [ ] Tests or manual verification steps are included.
- [ ] Documentation is updated when public APIs change.
- [ ] No secrets, personal data, or generated build outputs are committed.

## Bug reports
Include the device model, Android version, expected behavior, actual behavior, and reproduction steps. Remove personal data from logs and screenshots.

## Code style
Use Java, descriptive names, small methods, null checks at public boundaries, and Android platform APIs where possible. Avoid adding dependencies without explaining why.
