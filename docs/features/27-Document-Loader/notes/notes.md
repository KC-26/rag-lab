# Document Loader Notes

- The loader currently includes every regular file recursively, without
  extension filtering.
- For directory loads, `filename` is a relative path, not only the basename;
  for a single-file load, it is the basename.
- Paths are resolved relative to the process working directory when given as
  relative paths. Run the application from the project root for `docs\data` to
  resolve as expected.
- The current `Main` lists filenames and optionally calls chat; it does not yet
  embed loaded documents or use them as chat context.
