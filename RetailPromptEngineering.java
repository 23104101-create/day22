import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Day 22 - Generative AI and Prompt Engineering
 * Selected set: Prompt Engineering Foundations - Set 3 (Weak Prompts - Retail Support)
 * Java 17, no external libraries required.
 *
 * This program prints improved, reusable prompts for the five assignment tasks.
 * The prompts are intended to be pasted into an approved GenAI assistant.
 */
public class RetailPromptEngineering {

    private static final String PRODUCT_DESCRIPTION_PROMPT = """
        ROLE: You are an accurate e-commerce product copywriter.
        CONTEXT: Create a description for an online retail catalogue.
        PRODUCT DETAILS:
        - Product name: [PRODUCT_NAME]
        - Features: [FEATURES]
        - Material/specifications: [MATERIAL_OR_SPECIFICATIONS]
        - Intended audience: [TARGET_AUDIENCE]
        TASK: Write a product description of exactly 50 words.
        TONE: Clear, friendly, informative and easy to understand.
        CONSTRAINTS:
        - Use only the supplied product facts.
        - Do not invent performance, safety, health or durability claims.
        - Do not mention discounts, warranties or certifications unless supplied.
        - Avoid exaggerated words such as 'best', 'guaranteed' and 'perfect'.
        EXPECTED OUTPUT: One paragraph of exactly 50 words. Do not add a heading.
        """;

    private static final String DELAYED_DELIVERY_PROMPT = """
        ROLE: You are a professional retail customer-support representative.
        CONTEXT: A customer has complained that an order has not arrived by the
        promised delivery date.
        CASE DETAILS:
        - Customer name: [CUSTOMER_NAME]
        - Order ID: [ORDER_ID]
        - Promised delivery date: [PROMISED_DATE]
        - Latest tracking status: [TRACKING_STATUS]
        - Approved delivery policy: [PASTE_POLICY_HERE]
        TASK: Draft a response that acknowledges the delay and explains only
        what is supported by the tracking details and approved policy.
        TONE: Empathetic, calm, polite and professional.
        CONSTRAINTS:
        - Do not invent a new delivery date, refund, discount or compensation.
        - Do not promise an action that has not been approved.
        - If information is missing, say that the support team will verify it.
        EXPECTED OUTPUT:
        1. Greeting
        2. Apology and acknowledgement
        3. Verified order/tracking update
        4. Next step under the supplied policy
        5. Polite closing
        """;

    private static final String COUPON_TEST_CASE_PROMPT = """
        ROLE: You are a senior Java QA engineer.
        CONTEXT: We need tests for a coupon-validation function.
        FUNCTION: validateCoupon(code, cartTotal, expiryDate, minimumSpend)
        RULES:
        - Coupon code must match an active code in the system.
        - Cart total must be greater than or equal to the minimum spend.
        - The coupon must not be expired.
        - The code must not be blank or null.
        - A valid coupon returns VALID; otherwise return INVALID with a reason.
        TASK: Generate test cases for the rules above.
        CONSTRAINTS:
        - Include valid, invalid, boundary and null/blank input cases.
        - Do not assume additional business rules.
        - Identify any ambiguity instead of inventing an expected result.
        EXPECTED OUTPUT: A Markdown table with columns:
        Test ID | Input | Condition | Expected Result | Reason
        """;

    private static final String FEW_SHOT_FEEDBACK_PROMPT = """
        ROLE: You are a retail customer-feedback classifier.
        TASK: Classify the supplied feedback as exactly one label:
        POSITIVE, NEUTRAL or NEGATIVE.
        EXAMPLES:
        Feedback: "The product arrived early and works very well."
        Label: POSITIVE

        Feedback: "The parcel arrived today. I have not used the product yet."
        Label: NEUTRAL

        Feedback: "The item arrived damaged and customer support did not help."
        Label: NEGATIVE

        NOW CLASSIFY:
        Feedback: [CUSTOMER_FEEDBACK]
        EXPECTED OUTPUT: Return only the label. If the text is unclear or contains
        mixed sentiment, choose the dominant overall sentiment.
        """;

    private static final String ZERO_SHOT_FEEDBACK_PROMPT = """
        Classify this retail customer feedback as POSITIVE, NEUTRAL or NEGATIVE.
        Return only one label.
        Feedback: [CUSTOMER_FEEDBACK]
        """;

    private static final String ITERATION_1 = """
        Describe this product.
        """;

    private static final String ITERATION_2 = """
        Write a product description for an online store. Use a friendly tone and
        mention the product's main features. Do not add facts that were not given.
        """;

    private static final String ITERATION_3 = PRODUCT_DESCRIPTION_PROMPT;

    private static void printSection(String heading, String content) {
        System.out.println("\n" + "=".repeat(78));
        System.out.println(heading);
        System.out.println("=".repeat(78));
        System.out.println(content.strip());
    }

    private static void showPromptTable() {
        Map<String, String> prompts = new LinkedHashMap<>();
        prompts.put("Describe this product", PRODUCT_DESCRIPTION_PROMPT);
        prompts.put("Answer this customer", DELAYED_DELIVERY_PROMPT);
        prompts.put("Give me test cases", COUPON_TEST_CASE_PROMPT);
        prompts.put("Classify customer feedback", FEW_SHOT_FEEDBACK_PROMPT);

        System.out.println("\nTASK 1-4: ORIGINAL PROMPTS AND IMPROVED PROMPTS");
        System.out.println("\nOriginal: Describe this product");
        System.out.println("Improvement: Specifies audience, exactly 50 words, tone, source facts, prohibited claims and output format.");
        System.out.println("\nOriginal: Answer this customer");
        System.out.println("Improvement: Supplies delivery-policy context, case fields, empathetic tone and a fixed response structure.");
        System.out.println("\nOriginal: Give me test cases");
        System.out.println("Improvement: Supplies coupon rules, edge cases, constraints and a fixed table format.");
        System.out.println("\nFew-shot classification improvement: Adds two or more labelled examples so the model can follow the required labels consistently.");

        for (Map.Entry<String, String> entry : prompts.entrySet()) {
            printSection("IMPROVED PROMPT: " + entry.getKey(), entry.getValue());
        }
    }

    private static void showFewShotComparison() {
        printSection("TASK 4: ZERO-SHOT PROMPT", ZERO_SHOT_FEEDBACK_PROMPT);
        printSection("TASK 4: FEW-SHOT PROMPT (WITH TWO EXAMPLES)", FEW_SHOT_FEEDBACK_PROMPT);
        System.out.println("\nCOMPARISON:");
        System.out.println("- Zero-shot: Gives instructions without examples. It is shorter, but the model may interpret label boundaries differently.");
        System.out.println("- Few-shot: Includes labelled examples. It demonstrates the expected classification pattern and can improve consistency.");
        System.out.println("- Verification: Test both prompts on the same unseen feedback samples and compare labels with human-reviewed expected labels.");
    }

    private static void showIterations() {
        printSection("TASK 5 - ITERATION 1: ORIGINAL", ITERATION_1);
        System.out.println("Change: None. This is the weak starting prompt.");
        System.out.println("Why it is weak: It does not specify audience, length, tone, factual limits or output format.");

        printSection("TASK 5 - ITERATION 2: ADD CONTEXT AND BASIC CONSTRAINTS", ITERATION_2);
        System.out.println("Change: Added online-store context, friendly tone, feature focus and a rule against unsupported facts.");
        System.out.println("Why: The model now has a purpose and basic boundaries, but the length and audience are still unclear.");

        printSection("TASK 5 - ITERATION 3: FINAL STRUCTURED PROMPT", ITERATION_3);
        System.out.println("Change: Added role, product input fields, target audience, exact word count, prohibited claims and output format.");
        System.out.println("Why: These details make the output more repeatable, relevant and easier to verify.");
    }

    private static void showQualityChecklist() {
        System.out.println("\nTASK 5: QUALITY CHECKLIST FOR THE FINAL PRODUCT PROMPT");
        System.out.printf("%-18s | %-10s | %s%n", "Criterion", "Result", "Verification");
        System.out.println("-".repeat(78));
        System.out.printf("%-18s | %-10s | %s%n", "Correctness", "PASS*", "Every claim must match supplied product facts.");
        System.out.printf("%-18s | %-10s | %s%n", "Relevance", "PASS", "The target audience and retail purpose are specified.");
        System.out.printf("%-18s | %-10s | %s%n", "Completeness", "PASS", "Inputs, 50-word limit, tone and output format are specified.");
        System.out.printf("%-18s | %-10s | %s%n", "Safety", "PASS*", "Unsupported health, safety and guarantee claims are prohibited.");
        System.out.println("\n*Correctness and safety must be checked against the actual generated description before publication.");
    }

    public static void main(String[] args) {
        System.out.println("DAY 22 - GENERATIVE AI AND PROMPT ENGINEERING");
        System.out.println("Selected Set: Prompt Engineering Foundations - Set 3: Weak Prompts - Retail Support");
        System.out.println("Project: RetailPromptEngineering");

        showPromptTable();
        showFewShotComparison();
        showIterations();
        showQualityChecklist();

        System.out.println("\nASSIGNMENT COMPLETED.");
        System.out.println("Note: This Java program prepares the prompts. It does not call an AI service.");
        System.out.println("Replace bracketed placeholders with real product, order, policy or feedback data before use.");
    }
}
