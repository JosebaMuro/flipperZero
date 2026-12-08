package es.flipperremote.ai

import android.content.Context
import android.graphics.Bitmap
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.genai.llminference.GraphOptions
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import com.google.mediapipe.tasks.genai.llminference.LlmInferenceSession

/**
 * IA 100 % en el móvil con MediaPipe LLM Inference (modelos .task, p. ej. Gemma 3n E2B con visión
 * o Gemma 3 1B solo texto). El modelo se carga una vez y se reutiliza.
 */
class OnDeviceAi(ctx: Context, modelPath: String, private val vision: Boolean) : AiBackend {
    override val label = if (vision) "En el móvil (texto + visión)" else "En el móvil (texto)"

    private val llm: LlmInference = LlmInference.createFromOptions(
        ctx,
        LlmInference.LlmInferenceOptions.builder()
            .setModelPath(modelPath)
            .setMaxTokens(2048)
            .apply { if (vision) setMaxNumImages(1) }
            .build(),
    )

    override fun generate(prompt: String, image: Bitmap?): String {
        val opts = LlmInferenceSession.LlmInferenceSessionOptions.builder()
            .setTopK(40)
            .setTemperature(0.3f)
            .apply {
                if (vision) setGraphOptions(GraphOptions.builder().setEnableVisionModality(true).build())
            }
            .build()
        val session = LlmInferenceSession.createFromOptions(llm, opts)
        try {
            session.addQueryChunk(prompt) // la plantilla de chat va dentro del .task
            if (vision && image != null) session.addImage(BitmapImageBuilder(image).build())
            return session.generateResponse()
        } finally {
            session.close()
        }
    }

    override fun close() {
        llm.close()
    }
}
