# Examples

## Example 1: Method Naming + Error Handling

**Diff input:**
```diff
- public ProductDTO getProduct(Long id) {
-     try { return repo.findById(id).map(this::toDTO).orElse(null); }
-     catch (Exception e) { return null; }
+ public ProductDTO findProduct(Long id) {
+     return repo.findById(id)
+         .map(this::toDTO)
+         .orElseThrow(() -> new ProductNotFoundException(id));
```

**Extracted rules:**
- NAMING: "Prefix query methods with `find`. Never use `get` or `fetch`."
- ERROR_HANDLING: "Throw domain-specific exceptions (e.g., `ProductNotFoundException`) instead of returning null. Never catch generic `Exception`."

---

## Example 2: Framework Convention + Structure

**Diff input:**
```diff
- @RequestMapping(value = "/products", method = RequestMethod.GET)
- public List<Product> products() {
-     List<Product> result = new ArrayList<>();
-     for (Product p : repo.findAll()) { result.add(p); }
-     return result;
+ @GetMapping("/products")
+ public ResponseEntity<List<ProductDTO>> findAllProducts() {
+     return ResponseEntity.ok(
+         repo.findAll().stream().map(this::toDTO).toList()
+     );
```

**Extracted rules:**
- FRAMEWORK: "Use shorthand mapping annotations (`@GetMapping`, `@PostMapping`) instead of `@RequestMapping`. Always wrap responses in `ResponseEntity`."
- STRUCTURE: "Use Stream API for collection transformations. Never use manual loops to build result lists."
- NAMING: "Prefix collection query methods with `findAll`."

---

## Example 3: Formatting-Only Change (Low Signal)

**Diff input:**
```diff
- import java.util.List;
- import java.util.Optional;
  import com.example.model.Product;
+ import java.util.List;
+ import java.util.Optional;
```

**Expected behavior:** Classify as STYLE with low confidence. Ask the user: "Detected an import ordering preference (project imports before JDK imports). Should I enforce this as a rule?"
