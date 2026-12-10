# API de JavaScript de Momentum (fz-sdk)

Fuente: definiciones TypeScript oficiales de Momentum (applications/system/js_app/packages/fz-sdk). Cada sección es un módulo; se importa con require("nombre").


## Módulo global (funciones sin require)

```ts
/**
 * Things from this module are automatically available to you without having to
 * explicitly import anything.
 * 
 * # SDK versioning and features
 * 
 * ## Motivation
 * It is very important that you check that features are implemented before you
 * use them. By adding the necessary checks, you ensure that your users get a
 * clear warning instead of a cryptic error message when running the script.
 * 
 * This system has been designed in collaboration with our community in order to
 * make things better for everybody involved. You can find out more in this
 * discussion: https://github.com/flipperdevices/flipperzero-firmware/pull/3961
 * 
 * ## Community agreement
 * Each interpreter implementation (aka "JS SDK", aka "JS API"), including
 * those found in third-party firmware distributions, defines two markers for
 * signaling what it supports: the **SDK version** and the
 * **extra feature set**.
 * 
 * The **SDK version** consists of two semver-like integer components: the major
 * version and the minor version. Like semver, the major version is bumped when
 * a breaking change is introduced (i.e. one that would require correction of
 * apps by their developers), and the minor version is bumped when a new
 * non-breaking feature is introduced. Because we have adopted TypeScript,
 * the https://www.semver-ts.org/ standard is used to determine whether a change
 * is breaking or not. The basis of `semver-ts` is the "no new red squiggles"
 * rule.
 * 
 * Every major version is associated with a set of **extra features** that are
 * present in some firmware distributions but not others. Distributions may
 * cross-port features between each other, until at some point they get ported
 * into the upstream firmware distribution. With the next major release of the
 * JS SDK, all extra features present in the upstream distribution are now
 * declared **baseline features**, and thus no longer recognized as "extra
 * features".
 * 
 * Before using a feature, you must check that the interpreter that you're
 * running on actually supports it. If you don't, the portability of your
 * application will suffer.
 * 
 * ## Implementation
 * Use the following functions to check version compatibility:
 *   - `checkSdkCompatibility` when your script absolutely cannot function on an
 *     incompatible interpreter
 *   - `isSdkCompatible` when your script can leverage multiple interpreter
 *     editions to its advantage
 *   - `sdkCompatibilityStatus` when you need a detailed status on compatibility
 * 
 * Use the following functions to check feature compatibility:
 *   - `checkSdkFeatures` when your script absolutely cannot function on an
 *     incompatible interpreter
 *   - `doesSdkSupport` when your script can leverage multiple interpreter
 *     editions to its advantage
 * 
 * ## Automatic version enforcement
 * The SDK will automatically insert a call to `checkSdkCompatibility` in the
 * beginning of the resulting script. If you would like to disable this check
 * and instead use other manual compatibility checking facilities, edit your
 * `fz-sdk.config.json5`.
 * 
 * # Standard library
 * Standard library features are mostly unimplemented. This module defines,
 * among other things, the features that _are_ implemented.
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * @brief Checks compatibility between the script and the JS SDK that the
 *        firmware provides
 * 
 * @note You're looking at JS SDK v1.0
 * 
 * @param expectedMajor JS SDK major version expected by the script
 * @param expectedMinor JS SDK minor version expected by the script
 * @returns Compatibility status:
 *   - `"compatible"` if the script and the JS SDK are compatible
 *   - `"firmwareTooOld"` if the expected major version is larger than the
 *     version of the firmware, or if the expected minor version is larger than
 *     the version of the firmware
 *   - `"firmwareTooNew"` if the expected major version is lower than the
 *     version of the firmware
 * @version Added in JS SDK 0.1
 */
declare function sdkCompatibilityStatus(expectedMajor: number, expectedMinor: number):
    "compatible" | "firmwareTooOld" | "firmwareTooNew";

/**
 * @brief Checks compatibility between the script and the JS SDK that the
 *        firmware provides in a boolean fashion
 * 
 * @note You're looking at JS SDK v1.0
 * 
 * @param expectedMajor JS SDK major version expected by the script
 * @param expectedMinor JS SDK minor version expected by the script
 * @returns `true` if the two are compatible, `false` otherwise
 * @version Added in JS SDK 0.1
 */
declare function isSdkCompatible(expectedMajor: number, expectedMinor: number): boolean;

/**
 * @brief Asks the user whether to continue executing the script if the versions
 *        are not compatible. Does nothing if they are.
 * 
 * @note You're looking at JS SDK v1.0
 * 
 * @param expectedMajor JS SDK major version expected by the script
 * @param expectedMinor JS SDK minor version expected by the script
 * @version Added in JS SDK 0.1
 */
declare function checkSdkCompatibility(expectedMajor: number, expectedMinor: number): void | never;

/**
 * @brief Checks whether all of the specified extra features are supported by
 *        the interpreter.
 * @warning This function will return `false` if a queried feature is now
 *          recognized as a baseline feature. For more info, consult the module
 *          documentation.
 * @param features Array of named features to query
 * @version Added in JS SDK 0.1
 */
declare function doesSdkSupport(features: string[]): boolean;

/**
 * @brief Checks whether all of the specified extra features are supported by
 *        the interpreter, asking the user if they want to continue running the
 *        script if they're not.
 * @warning This function will act as if the feature is not implemented for
 *          features that are now recognized as baseline features. For more
 *          info, consult the module documentation.
 * @param features Array of named features to query
 * @version Added in JS SDK 0.1
 */
declare function checkSdkFeatures(features: string[]): void | never;

/**
 * @brief Pauses JavaScript execution for a while
 * @param ms How many milliseconds to pause the execution for
 * @version Added in JS SDK 0.1
 */
declare function delay(ms: number): void;

/**
 * @brief Prints to the GUI console view
 * @param args The arguments are converted to strings, concatenated without any
 *             spaces in between and printed to the console view
 * @version Added in JS SDK 0.1
 */
declare function print(...args: any[]): void;

/**
 * @brief Converts a string to a number
 * @param text The string to convert to a number
 * @param base Integer base (`2`...`16`), default: 10
 * @version Added in JS SDK 0.1
 */
declare function parseInt(text: string, base?: number): number;

/**
 * @brief Path to the directory containing the current script
 * @version Added in JS SDK 0.1
 */
declare const __dirname: string;

/**
 * @brief Path to the current script file
 * @version Added in JS SDK 0.1
 */
declare const __filename: string;

/**
 * @brief Runs a JS file and returns value from it
 * 
 * Reads a file at the specified path and runs it as JS, returning the last evaluated value.
 * 
 * The result is cached and this filepath will not re-evaluated on future
 * load() calls for this session.
 * 
 * @param path The path to the file
 * @param scope An object to use as global scope while running this file
 * @version Added in JS SDK 0.1
 */
declare function load(path: string, scope?: object): any;

/**
 * @brief Return 1-byte string whose ASCII code is the integer `n`
 * 
 * If `n` is not numeric or outside of `0-255` range, `null` is returned
 * 
 * @param n The ASCII code to convert to string
 * @version Added in JS SDK 0.1
 */
declare function chr(n: number): string | null;

/**
 * @brief Loads a natively implemented module
 * @param module The name of the module to load
 * @version Added in JS SDK 0.1
 */
declare function require(module: string): any;

/**
 * @brief Exit JavaScript with given message
 * @param message The error message to show to user
 * @version Added in JS SDK 0.1
 */
declare function die(message: string): never;

/**
 * @brief mJS Foreign Pointer type
 * 
 * JavaScript code cannot do anything with values of `RawPointer` type except
 * acquire them from native code and pass them right back to other parts of
 * native code. These values cannot be turned into something meaningful, nor can
 * be they modified.
 * 
 * @version Added in JS SDK 0.1
 */
declare type RawPointer = symbol & { "__tag__": "raw_ptr" };
// introducing a nominal type in a hacky way; the `__tag__` property doesn't really exist.

/**
 * @brief Holds raw bytes
 * @version Added in JS SDK 0.1
 */
declare class ArrayBuffer {
    /**
     * @brief The pointer to the byte buffer
     * @note Like other `RawPointer` values, this value is essentially useless
     *       to JS code.
     * @version Added in JS SDK 0.1
     */
    getPtr: RawPointer;
    /**
     * @brief The length of the buffer in bytes
     * @version Added in JS SDK 0.1
     */
    byteLength: number;
    /**
     * @brief Creates an `ArrayBuffer` that contains a sub-part of the buffer
     * @param start The index of the byte in the source buffer to be used as the
     *              start for the new buffer
     * @param end The index of the byte in the source buffer that follows the
     *            byte to be used as the last byte for the new buffer
     * @version Added in JS SDK 0.1
     */
    slice(start: number, end?: number): ArrayBuffer;
}

declare function ArrayBuffer(): ArrayBuffer;

declare type ElementType = "u8" | "i8" | "u16" | "i16" | "u32" | "i32";

declare class TypedArray<E extends ElementType> {
    /**
     * @brief The length of the buffer in bytes
     * @version Added in JS SDK 0.1
     */
    byteLength: number;
    /**
     * @brief The length of the buffer in typed elements
     * @version Added in JS SDK 0.1
     */
    length: number;
    /**
     * @brief The underlying `ArrayBuffer`
     * @version Added in JS SDK 0.1
     */
    buffer: ArrayBuffer;
}

declare class Uint8Array extends TypedArray<"u8"> { }
declare class Int8Array extends TypedArray<"i8"> { }
declare class Uint16Array extends TypedArray<"u16"> { }
declare class Int16Array extends TypedArray<"i16"> { }
declare class Uint32Array extends TypedArray<"u32"> { }
declare class Int32Array extends TypedArray<"i32"> { }

declare function Uint8Array(data: ArrayBuffer | number | number[]): Uint8Array;
declare function Int8Array(data: ArrayBuffer | number | number[]): Int8Array;
declare function Uint16Array(data: ArrayBuffer | number | number[]): Uint16Array;
declare function Int16Array(data: ArrayBuffer | number | number[]): Int16Array;
declare function Uint32Array(data: ArrayBuffer | number | number[]): Uint32Array;
declare function Int32Array(data: ArrayBuffer | number | number[]): Int32Array;

declare const console: {
    /**
     * @brief Prints to the UART logs at the `[I]` level
     * @param args The arguments are converted to strings, concatenated without any
     *             spaces in between and printed to the logs
     * @version Added in JS SDK 0.1
     */
    log(...args: any[]): void;
    /**
     * @brief Prints to the UART logs at the `[D]` level
     * @param args The arguments are converted to strings, concatenated without any
     *             spaces in between and printed to the logs
     * @version Added in JS SDK 0.1
     */
    debug(...args: any[]): void;
    /**
     * @brief Prints to the UART logs at the `[W]` level
     * @param args The arguments are converted to strings, concatenated without any
     *             spaces in between and printed to the logs
     * @version Added in JS SDK 0.1
     */
    warn(...args: any[]): void;
    /**
     * @brief Prints to the UART logs at the `[E]` level
     * @param args The arguments are converted to strings, concatenated without any
     *             spaces in between and printed to the logs
     * @version Added in JS SDK 0.1
     */
    error(...args: any[]): void;
};

declare class Array<T> {
    /**
     * @brief Takes items out of the array
     * 
     * Removes elements from the array and returns them in a new array
     * 
     * @param start The index to start taking elements from
     * @param deleteCount How many elements to take
     * @returns The elements that were taken out of the original array as a new
     *          array
     * @version Added in JS SDK 0.1
     */
    splice(start: number, deleteCount: number): T[];
    /**
     * @brief Adds a value to the end of the array
     * @param value The value to add
     * @returns New length of the array
     * @version Added in JS SDK 0.1
     */
    push(value: T): number;
    /**
     * @brief How many elements there are in the array
     * @version Added in JS SDK 0.1
     */
    length: number;
}

declare class String {
    /**
     * @brief How many characters there are in the string
     * @version Added in JS SDK 0.1
     */
    length: number;
    /**
     * @brief Returns the character code at an index in the string
     * @param index The index to consult
     * @version Added in JS SDK 0.1
     */
    charCodeAt(index: number): number;
    /**
     * See `charCodeAt`
     * @version Added in JS SDK 0.1
     */
    at(index: number): number;
    /**
     * @brief Return index of first occurrence of substr within the string or `-1` if not found
     * @param substr The string to search for
     * @param fromIndex The index to start searching from
     * @version Added in JS SDK 0.1
     */
    indexOf(substr: string, fromIndex?: number): number;
    /**
     * @brief Return a substring between two indices
     * @param start The index to start substring at
     * @param end The index to end substring at
     * @version Added in JS SDK 0.1
     */
    slice(start: number, end?: number): string;
    /**
     * @brief Return this string transformed to upper case
     * @version Added in JS SDK 0.1
     */
    toUpperCase(): string;
    /**
     * @brief Return this string transformed to lower case
     * @version Added in JS SDK 0.1
     */
    toLowerCase(): string;
}

declare class Boolean { }

declare class Function { }

declare class Number {
    /**
     * @brief Converts this number to a string
     * @param base Integer base (`2`...`16`), default: 10
     * @version Added in JS SDK 0.1
     */
    toString(base?: number): string;
}

declare class Object { }

declare class RegExp { }

declare interface IArguments { }

declare type Partial<O extends object> = { [K in keyof O]?: O[K] };
```


## Módulo event_loop

```ts
/**
 * Module for dealing with events
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * ```
 * 
 * The event loop is central to event-based programming in many frameworks, and
 * our JS subsystem is no exception. It is a good idea to familiarize yourself
 * with the event loop first before using any of the advanced modules (e.g. GPIO
 * and GUI).
 * 
 * # Conceptualizing the event loop
 * If you ever wrote JavaScript before, you have definitely seen callbacks. It's
 * when a function accepts another function (usually an anonymous one) as one of
 * the arguments, which it will call later on, e.g. when an event happens or
 * when data becomes ready:
 * ```js
 * setTimeout(function() { console.log("Hello, World!") }, 1000);
 * ```
 * 
 * Many JavaScript engines employ a queue that the runtime fetches events from
 * as they occur, subsequently calling the corresponding callbacks. This is done
 * in a long-running loop, hence the name "event loop". Here's the pseudocode
 * for a typical event loop:
 * ```js
 * while(loop_is_running()) {
 *     if(event_available_in_queue()) {
 *         let event = fetch_event_from_queue();
 *         let callback = get_callback_associated_with(event);
 *         if(callback)
 *             callback(get_extra_data_for(event));
 *     } else {
 *         // avoid wasting CPU time
 *         sleep_until_any_event_becomes_available();
 *     }
 * }
 * ```
 * 
 * Most JS runtimes enclose the event loop within themselves, so that most JS
 * programmers does not even need to be aware of its existence. This is not the
 * case with our JS subsystem.
 * 
 * # Example
 * This is how one would write something similar to the `setTimeout` example
 * above:
 * ```js
 * // import module
 * let eventLoop = require("event_loop");
 * 
 * // create an event source that will fire once 1 second after it has been created
 * let timer = eventLoop.timer("oneshot", 1000);
 * 
 * // subscribe a callback to the event source
 * eventLoop.subscribe(timer, function(_subscription, _item, eventLoop) {
 *     print("Hello, World!");
 *     eventLoop.stop();
 * }, eventLoop); // notice this extra argument. we'll come back to this later
 * 
 * // run the loop until it is stopped
 * eventLoop.run();
 * 
 * // the previous line will only finish executing once `.stop()` is called, hence
 * // the following line will execute only after "Hello, World!" is printed
 * print("Stopped");
 * ```
 * 
 * I promised you that we'll come back to the extra argument after the callback
 * function. Our JavaScript engine does not support closures (anonymous
 * functions that access values outside of their arguments), so we ask
 * `subscribe` to pass an outside value (namely, `eventLoop`) as an argument to
 * the callback so that we can access it. We can modify this extra state:
 * ```js
 * // this timer will fire every second
 * let timer = eventLoop.timer("periodic", 1000);
 * eventLoop.subscribe(timer, function(_subscription, _item, counter, eventLoop) {
 *     print("Counter is at:", counter);
 *     if(counter === 10)
 *         eventLoop.stop();
 *     // modify the extra arguments that will be passed to us the next time
 *     return [counter + 1, eventLoop];
 * }, 0, eventLoop);
 * ```
 * 
 * Because we have two extra arguments, if we return anything other than an
 * array of length 2, the arguments will be kept as-is for the next call.
 * 
 * The first two arguments that get passed to our callback are:
 *   - The subscription manager that lets us `.cancel()` our subscription
 *   - The event item, used for events that have extra data. Timer events do
 *     not, they just produce `undefined`.
 *
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * @ignore
 */
type Lit = undefined | null | {};

/**
 * Subscription control interface
 * @version Added in JS SDK 0.1
 */
export interface Subscription {
    /**
     * Cancels the subscription, preventing any future events managed by the
     * subscription from firing
     * @version Added in JS SDK 0.1
     */
    cancel(): void;
}

/**
 * Opaque event source identifier
 * @version Added in JS SDK 0.1
 */
export type Contract<Item = undefined> = symbol & { "__tag__": "contract" };
// introducing a nominal type in a hacky way; the `__tag__` property doesn't really exist.

/**
 * A callback can be assigned to an event loop to listen to an event. It may
 * return an array with values that will be passed to it as arguments the next
 * time that it is called. The first argument is always the subscription
 * manager, and the second argument is always the item that trigged the event.
 * The type of the item is defined by the event source.
 * @version Added in JS SDK 0.1
 */
export type Callback<Item, Args extends Lit[]> = (subscription: Subscription, item: Item, ...args: Args) => Args | undefined | void;

/**
 * Subscribes a callback to an event
 * @param contract Event identifier
 * @param callback Function to call when the event is triggered
 * @param args Initial arguments passed to the callback
 * @version Added in JS SDK 0.1
 */
export function subscribe<Item, Args extends Lit[]>(contract: Contract<Item>, callback: Callback<Item, Args>, ...args: Args): Subscription;
/**
 * Runs the event loop until it is stopped (potentially never)
 * @version Added in JS SDK 0.1
 */
export function run(): void | never;
/**
 * Stops the event loop
 * @version Added in JS SDK 0.1
 */
export function stop(): void;

/**
 * Creates a timer event that can be subscribed to just like any other event
 * @param mode Either `"oneshot"` or `"periodic"`
 * @param interval Timer interval in milliseconds
 * @version Added in JS SDK 0.1
 */
export function timer(mode: "oneshot" | "periodic", interval: number): Contract;

/**
 * Message queue
 * @version Added in JS SDK 0.1
 */
export declare class Queue<T> {
    /**
     * Message event
     * @version Added in JS SDK 0.1
     */
    input: Contract<T>;
    /**
     * Sends a message to the queue
     * @param message message to send
     * @version Added in JS SDK 0.1
     */
    send(message: T): void;
}

/**
 * Creates a message queue
 * @param length maximum queue capacity
 * @version Added in JS SDK 0.1
 */
export function queue<T>(length: number): Queue<T>;
```


## Módulo gui

```ts
/**
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * ```
 * 
 * This module depends on the `event_loop` module, so it _must_ only be imported
 * after `event_loop` is imported.
 * 
 * ## Conceptualizing GUI
 * ### Event loop
 * It is highly recommended to familiarize yourself with the event loop first
 * before doing GUI-related things.
 * 
 * ### Canvas
 * The canvas is just a drawing area with no abstractions over it. Drawing on
 * the canvas directly (i.e. not through a viewport) is useful in case you want
 * to implement a custom design element, but this is rather uncommon.
 * 
 * ### Viewport
 * A viewport is a window into a rectangular portion of the canvas. Applications
 * always access the canvas through a viewport.
 * 
 * ### View
 * In Flipper's terminology, a "View" is a fullscreen design element that
 * assumes control over the entire viewport and all input events. Different
 * types of views are available:
 * | View                 | Has JS adapter?       |
 * |----------------------|-----------------------|
 * | `button_menu`        | ✅                    |
 * | `button_panel`       | ✅                    |
 * | `byte_input`         | ✅                    |
 * | `dialog_ex`          | ✅ (as `dialog`)      |
 * | `empty_screen`       | ✅                    |
 * | `file_browser`       | ✅ (as `file_picker`) |
 * | `loading`            | ✅                    |
 * | `menu`               | ✅                    |
 * | `number_input`       | ✅                    |
 * | `popup`              | ✅                    |
 * | `submenu`            | ✅                    |
 * | `text_box`           | ✅                    |
 * | `text_input`         | ✅                    |
 * | `variable_item_list` | ✅ (as `vi_list`)     |
 * | `widget`             | ✅                    |
 * 
 * In JS, each view has its own set of properties (or just "props"). The
 * programmer can manipulate these properties in two ways:
 *   - Instantiate a `View` using the `makeWith(props)` method, passing an
 *     object with the initial properties
 *   - Call `set(name, value)` to modify a property of an existing `View`
 * 
 * ### View Dispatcher
 * The view dispatcher holds references to all the views that an application
 * needs and switches between them as the application makes requests to do so.
 * 
 * ### Scene Manager
 * The scene manager is an optional add-on to the view dispatcher that makes
 * managing applications with complex navigation flows easier. It is currently
 * inaccessible from JS.
 * 
 * ### Approaches
 * In total, there are three different approaches that you may take when writing
 * a GUI application:
 * | Approach       | Use cases                                                                    | Available from JS |
 * |----------------|------------------------------------------------------------------------------|-------------------|
 * | ViewPort only  | Accessing the graphics API directly, without any of the nice UI abstractions | ❌                |
 * | ViewDispatcher | Common UI elements that fit with the overall look of the system              | ✅                |
 * | SceneManager   | Additional navigation flow management for complex applications               | ❌                |
 * 
 * # Example
 * An example with three different views using the ViewDispatcher approach:
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let loadingView = require("gui/loading");
 * let submenuView = require("gui/submenu");
 * let emptyView = require("gui/empty_screen");
 * 
 * // Common pattern: declare all the views in an object. This is absolutely not
 * // required, but adds clarity to the script.
 * let views = {
 *     // the view dispatcher auto-✨magically✨ remembers views as they are created
 *     loading: loadingView.make(),
 *     empty: emptyView.make(),
 *     demos: submenuView.makeWith({
 *         items: [
 *             "Hourglass screen",
 *             "Empty screen",
 *             "Exit app",
 *         ],
 *     }),
 * };
 * 
 * // go to different screens depending on what was selected
 * eventLoop.subscribe(views.demos.chosen, function (_sub, index, gui, eventLoop, views) {
 *     if (index === 0) {
 *         gui.viewDispatcher.switchTo(views.loading);
 *     } else if (index === 1) {
 *         gui.viewDispatcher.switchTo(views.empty);
 *     } else if (index === 2) {
 *         eventLoop.stop();
 *     }
 * }, gui, eventLoop, views);
 * 
 * // go to the demo chooser screen when the back key is pressed
 * eventLoop.subscribe(gui.viewDispatcher.navigation, function (_sub, _, gui, views) {
 *     gui.viewDispatcher.switchTo(views.demos);
 * }, gui, views);
 * 
 * // run UI
 * gui.viewDispatcher.switchTo(views.demos);
 * eventLoop.run();
 * ```
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

export type Font = "primary" | "secondary" | "keyboard" | "big_numbers";
export type InputType = "press" | "release" | "short" | "long" | "repeat";

type Properties = { [K: string]: any };

export declare class View<Props extends Properties, Child> {
    /**
     * Assign value to property by name
     * @param property Name of the property
     * @param value Value to assign
     * @version Added in JS SDK 0.1
     */
    set<P extends keyof Props>(property: P, value: Props[P]): void;
    /**
     * Adds a child to the View
     * @param child Child to add
     * @version Added in JS SDK 0.2, extra feature `"gui-widget"`
     * @version Baseline since JS SDK 1.0
     */
    addChild<C extends Child>(child: C): void;
    /**
     * Removes all children from the View
     * @version Added in JS SDK 0.2, extra feature `"gui-widget"`
     * @version Baseline since JS SDK 1.0
     */
    resetChildren(): void;
    /**
     * Removes all previous children from the View and assigns new children
     * @param children The list of children to assign
     * @version Added in JS SDK 0.2, extra feature `"gui-widget"`
     * @version Baseline since JS SDK 1.0
     */
    setChildren(children: Child[]): void;
}

export declare class ViewFactory<Props extends Properties, Child, V extends View<Props, Child>> {
    /**
     * Create view instance with default values, can be changed later with set()
     * @version Added in JS SDK 0.1
     */
    make(): V;
    /**
     * Create view instance with custom values, can be changed later with set()
     * @param initial Dictionary of property names to values
     * @param children Optional list of children to add to the view
     * @version Added in JS SDK 0.1
     * @version Amended in JS SDK 0.2, extra feature `"gui-widget"`
     * @version Baseline since JS SDK 1.0
     */
    makeWith(initial: Partial<Props>, children?: Child[]): V;
}

/**
 * @version Added in JS SDK 0.1
 */
declare class ViewDispatcher {
    /**
     * Event source for `sendCustom` events
     * @version Added in JS SDK 0.1
     */
    custom: Contract<number>;
    /**
     * Event source for navigation events (back key presses)
     * @version Added in JS SDK 0.1
     */
    navigation: Contract;
    /**
     * View object currently shown
     * @version Added in JS SDK 0.1
     */
    currentView: View<any, any>;
    /**
     * Sends a number to the custom event handler
     * @param event number to send
     * @version Added in JS SDK 0.1
     */
    sendCustom(event: number): void;
    /**
     * Switches to a view
     * @param assoc View-ViewDispatcher association as returned by `add`
     * @version Added in JS SDK 0.1
     */
    switchTo(assoc: View<any, any>): void;
    /**
     * Sends this ViewDispatcher to the front or back, above or below all other
     * GUI viewports
     * @param direction Either `"front"` or `"back"`
     * @version Added in JS SDK 0.1
     */
    sendTo(direction: "front" | "back"): void;
}

/**
 * @version Added in JS SDK 0.1
 */
export const viewDispatcher: ViewDispatcher;
```


## Módulo gui/submenu

```ts
/**
 * Displays a scrollable list of clickable textual entries.
 * 
 * <img src="../images/submenu.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let submenuView = require("gui/submenu");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the GUI example.
 * 
 * # View props
 *   - `header`: Text displayed at the top of the screen in bold
 * 
 * @version Added in JS SDK 0.1
 * @version API changed in JS SDK 0.4
 * @module
 */

type Props = {
    header: string,
};
type Child = string;
declare class Submenu extends View<Props, Child> {
    chosen: Contract<number>;
}
declare class SubmenuFactory extends ViewFactory<Props, Child, Submenu> { }
declare const factory: SubmenuFactory;
export = factory;
```


## Módulo gui/dialog

```ts
/**
 * Displays a dialog with up to three options.
 * 
 * <img src="../images/dialog.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let dialogView = require("gui/dialog");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `header`: Text displayed in bold at the top of the screen
 *   - `text`: Text displayed in the middle of the string
 *   - `left`: Text for the left button
 *   - `center`: Text for the center button
 *   - `right`: Text for the right button
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {
    header: string,
    text: string,
    left: string,
    center: string,
    right: string,
}
type Child = never;
declare class Dialog extends View<Props, Child> {
    input: Contract<"left" | "center" | "right">;
}
declare class DialogFactory extends ViewFactory<Props, Child, Dialog> { }
declare const factory: DialogFactory;
export = factory;
```


## Módulo gui/text_box

```ts
/**
 * Displays a scrollable read-only text field.
 *
 * <img src="text_box.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let textBoxView = require("gui/text_box");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `text`: Text in the text box
 *   - `font`: The font to display the text in (`"text"` or `"hex"`)
 *   - `focus`: The initial focus of the text box (`"start"` or `"end"`)
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {
    text: string,
    font: "text" | "hex",
    focus: "start" | "end",
}
type Child = never;
declare class TextBox extends View<Props, Child> {
    chosen: Contract<number>;
}
declare class TextBoxFactory extends ViewFactory<Props, Child, TextBox> { }
declare const factory: TextBoxFactory;
export = factory;
```


## Módulo gui/text_input

```ts
/**
 * Displays a text input keyboard.
 * 
 * <img src="../images/text_input.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let textInputView = require("gui/text_input");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `header`: Text displayed at the top of the screen
 *   - `minLength`: Minimum allowed text length
 *   - `maxLength`: Maximum allowed text length
 *   - `defaultText`: Text to show by default
 *   - `defaultTextClear`: Whether to clear the default text on next character typed
 *   - `illegalSymbols`: Whether to show illegal filename symbols, available with JS feature `gui-textinput-illegalsymbols`
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {
    header: string,
    minLength: number,
    maxLength: number,
    defaultText: string,
    defaultTextClear: boolean,
    illegalSymbols: boolean,
}
type Child = never;
declare class TextInput extends View<Props, Child> {
    input: Contract<string>;
}
declare class TextInputFactory extends ViewFactory<Props, Child, TextInput> { }
declare const factory: TextInputFactory;
export = factory;
```


## Módulo gui/number_input

```ts
/**
 * Displays a number input keyboard.
 * 
 * <img src="../images/number_input.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let numberInputView = require("gui/number_input");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `header`: Text displayed at the top of the screen
 *   - `minValue`: Minimum allowed numeric value
 *   - `maxValue`: Maximum allowed numeric value
 *   - `defaultValue`: Default numeric value
 * 
 * @version Added in JS SDK 0.4
 * @module
 */

type Props = {
    header: string,
    minValue: number,
    maxValue: number,
    defaultValue: number,
}
type Child = never;
declare class NumberInput extends View<Props, Child> {
    input: Contract<number>;
}
declare class NumberInputFactory extends ViewFactory<Props, Child, NumberInput> { }
declare const factory: NumberInputFactory;
export = factory;
```


## Módulo gui/byte_input

```ts
/**
 * Displays a byte input keyboard.
 * 
 * <img src="../images/byte_input.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let byteInputView = require("gui/byte_input");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `header`: Text displayed at the top of the screen
 *   - `length`: Length of data to edit
 *   - `defaultData`: Data to show by default
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {
    header: string,
    length: number,
    defaultData: Uint8Array | ArrayBuffer,
}
type Child = never;
declare class ByteInput extends View<Props, Child> {
    input: Contract<string>;
}
declare class ByteInputFactory extends ViewFactory<Props, Child, ByteInput> { }
declare const factory: ByteInputFactory;
export = factory;
```


## Módulo gui/loading

```ts
/**
 * Displays an animated hourglass icon. Suppresses all `navigation` events,
 * making it impossible for the user to exit the view by pressing the back key.
 * 
 * <img src="../images/loading.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let loadingView = require("gui/loading");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the GUI example.
 * 
 * # View props
 * This view does not have any props.
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {};
type Child = never;
declare class Loading extends View<Props, Child> { }
declare class LoadingFactory extends ViewFactory<Props, Child, Loading> { }
declare const factory: LoadingFactory;
export = factory;
```


## Módulo gui/popup

```ts
/**
 * Like a Dialog, but with a built-in timer.
 * 
 * <img src="../images/popup.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let popupView = require("gui/popup");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the `gui.js` example script.
 * 
 * # View props
 *   - `header`: Text displayed in bold at the top of the screen
 *   - `text`: Text displayed in the middle of the string
 *   - `timeout`: Timeout, in milliseconds, after which the event will fire. The
 *     timer starts counting down when this property is assigned.
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {
    header: string,
    text: string,
    timeout: number,
}
type Child = never;
declare class Popup extends View<Props, Child> {
    timeout: Contract;
}
declare class PopupFactory extends ViewFactory<Props, Child, Popup> { }
declare const factory: PopupFactory;
export = factory;
```


## Módulo gui/empty_screen

```ts
/**
 * Displays nothing.
 * 
 * <img src="../images/empty.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let emptyView = require("gui/empty_screen");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the GUI example.
 * 
 * # View props
 * This view does not have any props.
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

type Props = {};
type Child = never;
declare class EmptyScreen extends View<Props, Child> { }
declare class EmptyScreenFactory extends ViewFactory<Props, Child, EmptyScreen> { }
declare const factory: EmptyScreenFactory;
export = factory;
```


## Módulo gui/widget

```ts
/**
 * Displays a combination of custom elements on one screen.
 * 
 * <img src="../images/widget.png" width="200" alt="Sample screenshot of the view" />
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gui = require("gui");
 * let emptyView = require("gui/widget");
 * ```
 * 
 * This module depends on the `gui` module, which in turn depends on the
 * `event_loop` module, so they _must_ be imported in this order. It is also
 * recommended to conceptualize these modules first before using this one.
 * 
 * # Example
 * For an example refer to the GUI example.
 * 
 * # View props
 * This view does not have any props.
 * 
 * # Children
 * This view has the elements as its children.
 * 
 * @version Added in JS SDK 0.2, extra feature `"gui-widget"`
 * @version Baseline since JS SDK 1.0
 * @module
 */

type Position = { x: number, y: number };
type Size = { w: number, h: number };
type Alignment = { align: `${"t" | "c" | "b"}${"l" | "m" | "r"}` };
type Font = { font: "primary" | "secondary" | "keyboard" | "big_numbers" };
type Text = { text: string };

type StringMultilineElement = { element: "string_multiline" } & Position & Alignment & Font & Text;
type StringElement = { element: "string" } & Position & Alignment & Font & Text;
type TextBoxElement = { element: "text_box", stripToDots: boolean } & Position & Size & Alignment & Text;
type TextScrollElement = { element: "text_scroll" } & Position & Size & Text;
type ButtonElement = { element: "button", button: "left" | "center" | "right" } & Text;
type IconElement = { element: "icon", iconData: IconData } & Position;
/**
 * @version Amended in JS SDK 0.3, extra feature `"gui-widget-extras"`
 * @version Baseline since JS SDK 1.0
 * */
type RectElement = { element: "rect", radius: number, fill: boolean } & Position & Size;
/**
 * @version Added in JS SDK 0.3, extra feature `"gui-widget-extras"`
 * @version Baseline since JS SDK 1.0
 * */
type CircleElement = { element: "circle", radius: number, fill: boolean } & Position;
/**
 * @version Added in JS SDK 0.3, extra feature `"gui-widget-extras"`
 * @version Baseline since JS SDK 1.0
 * */
type LineElement = { element: "line", x1: number, y1: number, x2: number, y2: number };

type Element = StringMultilineElement
    | StringElement
    | TextBoxElement
    | TextScrollElement
    | ButtonElement
    | IconElement
    | RectElement
    | CircleElement
    | LineElement;

type Props = {};
type Child = Element;
declare class ButtonEvent {
    key: "left" | "center" | "right";
    type: "press" | "release" | "short" | "long" | "repeat";
}
declare class Widget extends View<Props, Child> {
    /**
     * Event source for buttons. Only gets fired if there's a corresponding
     * button element.
     */
    button: Contract<ButtonEvent>;
}
declare class WidgetFactory extends ViewFactory<Props, Child, Widget> { }
declare const factory: WidgetFactory;
export = factory;
```


## Módulo gui/file_picker

```ts
/**
 * @brief Displays a file picker and returns the selected file, or undefined if cancelled
 * @param basePath The path to start at
 * @param extension The file extension(s) to show (like `.sub`, `.iso|.img`, `*`)
 * @version Added in JS SDK 0.1
 */
export declare function pickFile(basePath: string, extension: string): string | undefined;
```


## Módulo notification

```ts
/**
 * Module for using the color LED and vibration motor
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * @brief Signals success to the user via the color LED, speaker and vibration
 *        motor
 * @version Added in JS SDK 0.1
 */
export declare function success(): void;

/**
 * @brief Signals failure to the user via the color LED, speaker and vibration
 *        motor
 * @version Added in JS SDK 0.1
 */
export declare function error(): void;

/**
 * @version Added in JS SDK 0.1
 */
export type Color = "red" | "green" | "blue" | "yellow" | "cyan" | "magenta";

/**
 * @brief Displays a basic color on the color LED
 * @param color The color to display, see `Color`
 * @param duration The duration, either `"short"` (10ms) or `"long"` (100ms)
 * @version Added in JS SDK 0.1
 */
export declare function blink(color: Color, duration: "short" | "long"): void;
```


## Módulo subghz

```ts
/**
 * Module for using Sub-GHz transciever
 * @version Available with JS feature `subghz`
 * @module
 */

/**
 * @brief Initialize Sub-GHz module
 */
export declare function setup(): void;

/**
 * @brief Deinitialize Sub-GHz module
 */
export declare function end(): void;

/**
 * @brief Set radio to receive mode
 */
export declare function setRx(): void;

/**
 * @brief Set radio to idle mode
 */
export declare function setIdle(): void;

/**
 * @brief Return current RSSI on current frequency, or undefined if radio is not in receive mode
 */
export declare function getRssi(): number | undefined;

type RadioState = "RX" | "TX" | "IDLE" | "";

/**
 * @brief Get current radio mode/state
 */
export declare function getState(): RadioState;

/**
 * @brief Get currently selected frequency
 */
export declare function getFrequency(): number;

/**
 * @brief Change current frequency, radio must be in idle mode
 * 
 * Returns the effective frequency, since radio module cant use all precise
 * values and instead chooses closest one available
 * 
 * @param frequency What frequency to use
 */
export declare function setFrequency(frequency: number): number;

/**
 * @brief Check whether the radio module in use is internal or external
 */
export declare function isExternal(): boolean;

/**
 * @brief Transmit a .sub file, return true on success or error on failure
 * @param path What .sub file to transmit
 * @param repeat How many times to repeat the signal
 */
export declare function transmitFile(path: string, repeat?: number): true;
```


## Módulo infrared

```ts
/**
 * Module for using Infrared blaster/receptor
 * @version Available with JS feature `infrared-send`
 * @module
 */

/**
 * Sends an IR signal using a known protocol by Flipper Firmware
 * @param address Note that the address expects a number. If you're reading from Flipper's IR files, the address is usually in little-endian hex format. Javascript numbers are defined as big endian by default.
 * @param command Note that the command expects a number. If you're reading from Flipper's IR files, the command is usually in little-endian hex format. Javascript numbers are defined as big endian by default.
 * @param options Repeat marks the signal as a repeat signal, times indicates how many times to send the signal
 */
export declare function sendSignal(
  protocol:
    | "NEC"
    | "NECext"
    | "NEC42"
    | "NEC42ext"
    | "Samsung32"
    | "RC6"
    | "RC5"
    | "RC5X"
    | "SIRC"
    | "SIRC15"
    | "SIRC20"
    | "Kaseikyo"
    | "RCA",
  address: number,
  command: number,
  options?: { repeat?: boolean; times?: number },
): void;

/**
 * Sends a signal from an unknown protocol
 * @param startFromMark defaults to true
 */
export declare function sendRawSignal(
  timings: number[],
  startFromMark?: boolean,
  advancedSettings?: { frequency: number; dutyCycle: number },
): void;
```


## Módulo badusb

```ts
/**
 * @brief Special key codes that this module recognizes
 * @version Added in JS SDK 0.1
 */
export type ModifierKey = "CTRL" | "SHIFT" | "ALT" | "GUI";

/** @version Added in JS SDK 0.1 */
export type MainKey =
    "DOWN" | "LEFT" | "RIGHT" | "UP" |

    "ENTER" | "PAUSE" | "CAPSLOCK" | "DELETE" | "BACKSPACE" | "END" | "ESC" |
    "HOME" | "INSERT" | "NUMLOCK" | "PAGEUP" | "PAGEDOWN" | "PRINTSCREEN" |
    "SCROLLLOCK" | "SPACE" | "TAB" | "MENU" |

    "F1" | "F2" | "F3" | "F4" | "F5" | "F6" | "F7" | "F8" | "F9" | "F10" |
    "F11" | "F12" | "F13" | "F14" | "F15" | "F16" | "F17" | "F18" | "F19" |
    "F20" | "F21" | "F22" | "F23" | "F24" |

    "NUM0" | "NUM1" | "NUM2" | "NUM3" | "NUM4" | "NUM5" | "NUM6" | "NUM7" |
    "NUM8" | "NUM9" |

    "\n" | " " | "!" | "\"" | "#" | "$" | "%" | "&" | "'" | "(" | ")" | "*" |
    "+" | "," | "-" | "." | "/" | ":" | ";" | "<" | ">" | "=" | "?" | "@" | "[" |
    "]" | "\\" | "^" | "_" | "`" | "{" | "}" | "|" | "~" |

    "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9" |

    "A" | "B" | "C" | "D" | "E" | "F" | "G" | "H" | "I" | "J" | "K" | "L" |
    "M" | "N" | "O" | "P" | "Q" | "R" | "S" | "T" | "U" | "V" | "W" | "X" |
    "Y" | "Z" |

    "a" | "b" | "c" | "d" | "e" | "f" | "g" | "h" | "i" | "j" | "k" | "l" |
    "m" | "n" | "o" | "p" | "q" | "r" | "s" | "t" | "u" | "v" | "w" | "x" |
    "y" | "z";

/** @version Added in JS SDK 0.1 */
export type KeyCode = MainKey | ModifierKey | number;

/**
 * @brief Initializes the module
 * 
 * Automatically unlocks USB profile, so qFlipper connection will be interrupted.
 * 
 * @param settings USB device settings. Omit to select default parameters
 * @version Added in JS SDK 0.1
 */
export declare function setup(settings?: { vid: number, pid: number, mfrName?: string, prodName?: string, layoutPath?: string }): void;

/**
 * @brief Tells whether the virtual USB HID device has successfully connected
 * @version Added in JS SDK 0.1
 */
export declare function isConnected(): boolean;

/**
 * @brief Presses one or multiple keys at once, then releases them
 * @param keys The arguments represent a set of keys to. Out of that set, only
 *             one of the keys may represent a "main key" (see `MainKey`), with
 *             the rest being modifier keys (see `ModifierKey`).
 * @version Added in JS SDK 0.1
 */
export declare function press(...keys: KeyCode[]): void;

/**
 * @brief Presses one or multiple keys at once without releasing them
 * @param keys The arguments represent a set of keys to. Out of that set, only
 *             one of the keys may represent a "main key" (see `MainKey`), with
 *             the rest being modifier keys (see `ModifierKey`).
 * @version Added in JS SDK 0.1
 */
export declare function hold(...keys: KeyCode[]): void;

/**
 * @brief Releases one or multiple keys at once
 * @param keys The arguments represent a set of keys to. Out of that set, only
 *             one of the keys may represent a "main key" (see `MainKey`), with
 *             the rest being modifier keys (see `ModifierKey`).
 * @version Added in JS SDK 0.1
 */
export declare function release(...keys: KeyCode[]): void;

/**
 * @brief Prints a string by repeatedly pressing and releasing keys
 * @param string The string to print
 * @param delay How many milliseconds to wait between key presses
 * @version Added in JS SDK 0.1
 */
export declare function print(string: string, delay?: number): void;

/**
 * @brief Prints a string by repeatedly pressing and releasing keys. Presses
 *        "Enter" after printing the string
 * @param string The string to print
 * @param delay How many milliseconds to wait between key presses
 * @version Added in JS SDK 0.1
 */
export declare function println(string: string, delay?: number): void;

/**
 * @brief Prints a string by Alt+Numpad method - works only on Windows!
 * @param string The string to print
 * @param delay How many milliseconds to wait between key presses
 * @version Added in JS SDK 0.1
 */
export declare function altPrint(string: string, delay?: number): void;

/**
 * @brief Prints a string by Alt+Numpad method - works only on Windows!
 *        Presses "Enter" after printing the string
 * @param string The string to print
 * @param delay How many milliseconds to wait between key presses
 * @version Added in JS SDK 0.1
 */
export declare function altPrintln(string: string, delay?: number): void;

/**
 * @brief Releases usb, optional, but allows to switch usb profile
 * @version Added in JS SDK 0.1
 */
export declare function quit(): void;
```


## Módulo gpio

```ts
/**
 * Module for accessing the GPIO (General Purpose Input/Output) ports
 * 
 * ```js
 * let eventLoop = require("event_loop");
 * let gpio = require("gpio");
 * ```
 * 
 * This module depends on the `event_loop` module, so it _must_ only be imported
 * after `event_loop` is imported.
 * 
 * # Example
 * ```js
 * let eventLoop = require("event_loop");
 * let gpio = require("gpio");
 * 
 * let led = gpio.get("pc3");
 * led.init({ direction: "out", outMode: "push_pull" });
 * 
 * led.write(true);
 * delay(1000);
 * led.write(false);
 * delay(1000);
 * ```
 * 
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * @version Added in JS SDK 0.1
 */
export interface Mode {
    direction: "in" | "out";
    outMode?: "push_pull" | "open_drain";
    inMode?: "analog" | "plain_digital" | "interrupt" | "event";
    edge?: "rising" | "falling" | "both";
    pull?: "up" | "down";
}

/**
 * @version Added in JS SDK 0.1
 */
export interface Pin {
    /**
     * Configures a pin. This may be done several times.
     * @param mode Pin configuration object
     * @version Added in JS SDK 0.1
     */
    init(mode: Mode): void;
    /**
     * Sets the output value of a pin if it's been configured with
     * `direction: "out"`.
     * @param value Logic value to output
     * @version Added in JS SDK 0.1
     */
    write(value: boolean): void;
    /**
     * Gets the input value of a pin if it's been configured with
     * `direction: "in"`, but not `inMode: "analog"`.
     * @version Added in JS SDK 0.1
     */
    read(): boolean;
    /**
     * Gets the input voltage of a pin in millivolts if it's been configured
     * with `direction: "in"` and `inMode: "analog"`
     * @version Added in JS SDK 0.1
     */
    readAnalog(): number;
    /**
     * Returns an `event_loop` event that can be used to listen to interrupts,
     * as configured by `init`
     * @version Added in JS SDK 0.1
     */
    interrupt(): Contract;
    /**
     * Determines whether this pin supports PWM. If `false`, all other
     * PWM-related methods on this pin will throw an error when called.
     * @note On Flipper Zero only pins PA4 and PA7 support PWM
     * @version Added in JS SDK 0.2, extra feature `"gpio-pwm"`
     * @version Baseline since JS SDK 1.0
     */
    isPwmSupported(): boolean;
    /**
     * Sets PWM parameters and starts the PWM. Configures the pin with
     * `{ direction: "out", outMode: "push_pull" }`. Throws an error if PWM is
     * not supported on this pin.
     * @param freq Frequency in Hz
     * @param duty Duty cycle in %
     * @version Added in JS SDK 0.2, extra feature `"gpio-pwm"`
     * @version Baseline since JS SDK 1.0
     */
    pwmWrite(freq: number, duty: number): void;
    /**
     * Determines whether PWM is running. Throws an error if PWM is not
     * supported on this pin.
     * @version Added in JS SDK 0.2, extra feature `"gpio-pwm"`
     * @version Baseline since JS SDK 1.0
     */
    isPwmRunning(): boolean;
    /**
     * Stops PWM. Does not restore previous pin configuration. Throws an error
     * if PWM is not supported on this pin.
     * @version Added in JS SDK 0.2, extra feature `"gpio-pwm"`
     * @version Baseline since JS SDK 1.0
     */
    pwmStop(): void;
}

/**
 * Returns an object that can be used to manage a GPIO pin. For the list of
 * available pins, see https://docs.flipper.net/gpio-and-modules#miFsS
 * @param pin Pin name (e.g. `"PC3"`) or number (e.g. `7`)
 * @version Added in JS SDK 0.1
 */
export function get(pin: string | number): Pin;
```


## Módulo i2c

```ts
/**
 * I2C bus communication
 * @version Available with JS feature `i2c`
 * @module
 */

/**
 * @brief Check if there is an I2C device ready on the bus
 * @param address The device address to check
 * @param timeout Timeout in milliseconds
 */
export declare function isDeviceReady(address: number, timeout?: number): boolean;

/**
 * @brief Write data to I2C device and return success status
 * @param address The device address to write to
 * @param data The data to write to the device
 * @param timeout Timeout in milliseconds
 */
export declare function write(address: number, data: number[] | ArrayBuffer, timeout?: number): boolean;

/**
 * @brief Read data from I2C device or return undefined on failure
 * @param address The device address to read from
 * @param length How many bytes to read
 * @param timeout Timeout in milliseconds
 */
export declare function read(address: number, length: number, timeout?: number): ArrayBuffer | undefined;

/**
 * @brief Write data then read from I2C device or return undefined on failure
 * @param address The device address to talk to
 * @param writeData The data to write to the device
 * @param readLength How many bytes to read
 * @param timeout Timeout in milliseconds
 */
export declare function writeRead(address: number, writeData: number[] | ArrayBuffer, readLength: number, timeout?: number): ArrayBuffer | undefined;
```


## Módulo spi

```ts
/**
 * SPI bus communication
 * @version Available with JS feature `spi`
 * @module
 */

/**
 * @brief Acquire SPI bus
 */
export declare function acquire(): void;

/**
 * @brief Release SPI bus
 */
export declare function release(): void;

/**
 * @brief Write data to SPI bus and return success status
 * @param data The data to write
 * @param timeout Timeout in milliseconds
 */
export declare function write(data: number[] | ArrayBuffer, timeout?: number): boolean;

/**
 * @brief Read data from SPI bus or return undefined on failure
 * @param length How many bytes to read
 * @param timeout Timeout in milliseconds
 */
export declare function read(length: number, timeout?: number): ArrayBuffer | undefined;

/**
 * @brief Write and read data on SPI bus or return undefined on failure
 * @param data The data to write, its length also indicates how many bytes will be read
 * @param timeout Timeout in milliseconds
 */
export declare function writeRead(data: number[] | ArrayBuffer, timeout?: number): ArrayBuffer | undefined;
```


## Módulo serial

```ts
/**
 * Module for accessing the serial port
 * @version Added in JS SDK 0.1
 * @module
 */

export interface Framing {
    /**
     * @note 6 data bits can only be selected when parity is enabled (even or
     * odd)
     * @note 9 data bits can only be selected when parity is disabled (none)
     */
    dataBits: "6" | "7" | "8" | "9";
    parity: "none" | "even" | "odd";
    /**
     * @note LPUART only supports whole stop bit lengths (i.e. 1 and 2 but not
     * 0.5 and 1.5)
     */
    stopBits: "0.5" | "1" | "1.5" | "2";
}

/**
 * @brief Initializes the serial port
 * 
 * Automatically disables Expansion module service to prevent interference.
 * 
 * @param port The port to initialize (`"lpuart"` or `"usart"`)
 * @param baudRate Baud rate
 * @param framing See `Framing` type
 * @version Added in JS SDK 0.1
 * @version Added `framing` parameter in JS SDK 0.3, extra feature `"serial-framing"`
 * @version Baseline since JS SDK 1.0
 */
export declare function setup(port: "lpuart" | "usart", baudRate: number, framing?: Framing): void;

/**
 * @brief Writes data to the serial port
 * @param value The data to write:
 *                - Strings will get sent as ASCII.
 *                - Numbers will get sent as a single byte.
 *                - Arrays of numbers will get sent as a sequence of bytes.
 *                - `ArrayBuffer`s and `TypedArray`s will be sent as a sequence
 *                  of bytes.
 * @version Added in JS SDK 0.1
 */
export declare function write<E extends ElementType>(value: string | number | number[] | ArrayBuffer | TypedArray<E>): void;

/**
 * @brief Reads data from the serial port
 * @param length The number of bytes to read
 * @param timeout The number of time, in milliseconds, after which this function
 *                will give up and return what it read up to that point. If
 *                unset, the function will wait forever.
 * @returns The received data interpreted as ASCII, or `undefined` if 0 bytes
 *          were read.
 * @version Added in JS SDK 0.1
 */
export declare function read(length: number, timeout?: number): string | undefined;

/**
 * @brief Reads data from the serial port
 * 
 * Data is read one character after another until either a `\r` or `\n`
 * character is received, neither of which is included in the result.
 * 
 * @param timeout The number of time, in milliseconds, after which this function
 *                will give up and return what it read up to that point. If
 *                unset, the function will wait forever. The timeout only
 *                applies to characters, not entire strings.
 * @returns The received data interpreted as ASCII, or `undefined` if 0 bytes
 *          were read.
 * @version Added in JS SDK 0.1
 */
export declare function readln(timeout?: number): string;

/**
 * @brief Read any available amount of data from the serial port
 * 
 * Can be useful to avoid starving your loop with small reads.
 * 
 * @param timeout The number of time, in milliseconds, after which this function
 *                will give up and return nothing. If unset, the function will
 *                wait forever.
 * @returns The received data interpreted as ASCII, or `undefined` if 0 bytes
 *          were read.
 * @version Added in JS SDK 0.1
 */
export declare function readAny(timeout?: number): string | undefined;

/**
 * @brief Reads data from the serial port
 * @param length The number of bytes to read
 * @param timeout The number of time, in milliseconds, after which this function
 *                will give up and return what it read up to that point. If
 *                unset, the function will wait forever.
 * @returns The received data as an ArrayBuffer, or `undefined` if 0 bytes were
 *          read.
 * @version Added in JS SDK 0.1
 */
export declare function readBytes(length: number, timeout?: number): ArrayBuffer;

/**
 * @brief Reads data from the serial port, trying to match it to a pattern
 * @param patterns A single pattern or an array of patterns:
 *                   - If the argument is a single `string`, this function will
 *                     match against the given string.
 *                   - If the argument is an array of `number`s, this function
 *                     will match against the given sequence of bytes,
 *                   - If the argument is an array of `string`s, this function
 *                     will match against any string out of the ones that were
 *                     provided.
 *                   - If the argument is an array of arrays of `number`s, this
 *                     function will match against any sequence of bytes out of
 *                     the ones that were provided.
 * @param timeout The number of time, in milliseconds, after which this function
 *                will give up and return what it read up to that point. If
 *                unset, the function will wait forever. The timeout only
 *                applies to characters, not entire strings.
 * @returns The index of the matched pattern if multiple were provided, or 0 if
 *          only one was provided and it matched, or `undefined` if none of the
 *          patterns matched.
 * @version Added in JS SDK 0.1
 */
export declare function expect(patterns: string | number[] | string[] | number[][], timeout?: number): number | undefined;

/**
 * @brief Deinitializes the serial port, allowing multiple initializations per script run
 * @version Added in JS SDK 0.1
 */
export declare function end(): void;
```


## Módulo storage

```ts
/**
 * Module for accessing the filesystem
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * File readability mode:
 *   - `"r"`: read-only
 *   - `"w"`: write-only
 *   - `"rw"`: read-write
 * @version Added in JS SDK 0.1
 */
export type AccessMode = "r" | "w" | "rw";

/**
 * File creation mode:
 *   - `"open_existing"`: open file or fail if it doesn't exist
 *   - `"open_always"`: open file or create a new empty one if it doesn't exist
 *   - `"open_append"`: open file and set r/w pointer to EOF, or create a new one if it doesn't exist
 *   - `"create_new"`: create new file or fail if it exists
 *   - `"create_always"`: truncate and open file, or create a new empty one if it doesn't exist
 * @version Added in JS SDK 0.1
 */
export type OpenMode = "open_existing" | "open_always" | "open_append" | "create_new" | "create_always";

/**
 * Standard UNIX timestamp
 * @version Added in JS SDK 0.1
 */
export type Timestamp = number;

/**
 * File information structure
 * @version Added in JS SDK 0.1
 */
export declare class FileInfo {
    /**
     * Full path (e.g. "/ext/test", returned by `stat`) or file name
     * (e.g. "test", returned by `readDirectory`)
     * @version Added in JS SDK 0.1
     */
    path: string;
    /**
     * Is the file a directory?
     * @version Added in JS SDK 0.1
     */
    isDirectory: boolean;
    /**
     * File size in bytes, or 0 in the case of directories
     * @version Added in JS SDK 0.1
     */
    size: number;
    /**
     * Time of last access as a UNIX timestamp
     * @version Added in JS SDK 0.1
     */
    accessTime: Timestamp;
}

/**
 * Filesystem information structure
 * @version Added in JS SDK 0.1
 */
export declare class FsInfo {
    /**
     * Total size of the filesystem, in bytes
     * @version Added in JS SDK 0.1
     */
    totalSpace: number;
    /**
     * Free space in the filesystem, in bytes
     * @version Added in JS SDK 0.1
     */
    freeSpace: number;
}

// file operations

/**
 * File class
 * @version Added in JS SDK 0.1
 */
export declare class File {
    /**
     * Closes the file. After this method is called, all other operations
     * related to this file become unavailable.
     * @returns `true` on success, `false` on failure
     * @version Added in JS SDK 0.1
     */
    close(): boolean;
    /**
     * Is the file currently open?
     * @version Added in JS SDK 0.1
     */
    isOpen(): boolean;
    /**
     * Reads bytes from a file opened in read-only or read-write mode
     * @param mode The data type to interpret the bytes as: a `string` decoded
     *             from ASCII data (`"ascii"`), or an `ArrayBuf` (`"binary"`)
     * @param bytes How many bytes to read from the file
     * @returns an `ArrayBuf` if the mode is `"binary"`, a `string` if the mode
     *          is `ascii`. The number of bytes that was actually read may be
     *          fewer than requested.
     * @version Added in JS SDK 0.1
     */
    read<T extends ArrayBuffer | string>(mode: T extends ArrayBuffer ? "binary" : "ascii", bytes: number): T;
    /**
     * Writes bytes to a file opened in write-only or read-write mode
     * @param data The data to write: a string that will be ASCII-encoded, or an
     *             ArrayBuf
     * @returns the amount of bytes that was actually written
     * @version Added in JS SDK 0.1
     */
    write(data: ArrayBuffer | string): number;
    /**
     * Moves the R/W pointer forward
     * @param bytes How many bytes to move the pointer forward by
     * @returns `true` on success, `false` on failure
     * @version Added in JS SDK 0.1
     */
    seekRelative(bytes: number): boolean;
    /**
     * Moves the R/W pointer to an absolute position inside the file
     * @param bytes The position inside the file
     * @returns `true` on success, `false` on failure
     * @version Added in JS SDK 0.1
     */
    seekAbsolute(bytes: number): boolean;
    /**
     * Gets the absolute position of the R/W pointer in bytes
     * @version Added in JS SDK 0.1
     */
    tell(): number;
    /**
     * Discards the data after the current position of the R/W pointer in a file
     * opened in either write-only or read-write mode.
     * @returns `true` on success, `false` on failure
     * @version Added in JS SDK 0.1
     */
    truncate(): boolean;
    /**
     * Reads the total size of the file in bytes
     * @version Added in JS SDK 0.1
     */
    size(): number;
    /**
     * Detects whether the R/W pointer has reached the end of the file
     * @version Added in JS SDK 0.1
     */
    eof(): boolean;
    /**
     * Copies bytes from the R/W pointer in the current file to the R/W pointer
     * in another file
     * @param dest The file to copy the bytes into
     * @param bytes The number of bytes to copy
     * @returns `true` on success, `false` on failure
     * @version Added in JS SDK 0.1
     */
    copyTo(dest: File, bytes: number): boolean;
}

/**
 * Opens a file
 * @param path The path to the file
 * @param accessMode `"r"`, `"w"` or `"rw"`; see `AccessMode`
 * @param openMode `"open_existing"`, `"open_always"`, `"open_append"`,
 *                 `"create_new"` or `"create_always"`; see `OpenMode`
 * @returns a `File` on success, or `undefined` on failure
 * @version Added in JS SDK 0.1
 */
export declare function openFile(path: string, accessMode: AccessMode, openMode: OpenMode): File | undefined;
/**
 * Detects whether a file exists
 * @param path The path to the file
 * @returns `true` on success, `false` on failure
 * @version Added in JS SDK 0.1
 */
export declare function fileExists(path: string): boolean;

// directory operations

/**
 * Reads the list of files in a directory
 * @param path The path to the directory
 * @returns Array of `FileInfo` structures with directory entries,
 *          or `undefined` on failure
 * @version Added in JS SDK 0.1
 */
export declare function readDirectory(path: string): FileInfo[] | undefined;
/**
 * Detects whether a directory exists
 * @param path The path to the directory
 * @version Added in JS SDK 0.1
 */
export declare function directoryExists(path: string): boolean;
/**
 * Creates an empty directory
 * @param path The path to the new directory
 * @returns `true` on success, `false` on failure
 * @version Added in JS SDK 0.1
 */
export declare function makeDirectory(path: string): boolean;

// common (file/dir) operations

/**
 * Detects whether a file or a directory exists
 * @param path The path to the file or directory
 * @version Added in JS SDK 0.1
 */
export declare function fileOrDirExists(path: string): boolean;
/**
 * Acquires metadata about a file or directory
 * @param path The path to the file or directory
 * @returns A `FileInfo` structure or `undefined` on failure
 * @version Added in JS SDK 0.1
 */
export declare function stat(path: string): FileInfo | undefined;
/**
 * Removes a file or an empty directory
 * @param path The path to the file or directory
 * @returns `true` on success, `false` on failure
 * @version Added in JS SDK 0.1
 */
export declare function remove(path: string): boolean;
/**
 * Removes a file or recursively removes a possibly non-empty directory
 * @param path The path to the file or directory
 * @returns `true` on success, `false` on failure
 * @version Added in JS SDK 0.1
 */
export declare function rmrf(path: string): boolean;
/**
 * Renames or moves a file or directory
 * @param oldPath The old path to the file or directory
 * @param newPath The new path that the file or directory will become accessible
 *                under
 * @returns `true` on success, `false` on failure
 * @version Added in JS SDK 0.1
 */
export declare function rename(oldPath: string, newPath: string): boolean;
/**
 * Copies a file or recursively copies a possibly non-empty directory
 * @param oldPath The original path to the file or directory
 * @param newPath The new path that the copy of the file or directory will be
 *                accessible under
 * @version Added in JS SDK 0.1
 */
export declare function copy(oldPath: string, newPath: string): boolean;
/**
 * Fetches generic information about a filesystem
 * @param filesystem The path to the filesystem (e.g. `"/ext"` or `"/int"`)
 * @version Added in JS SDK 0.1
 */
export declare function fsInfo(filesystem: string): FsInfo | undefined;
/**
 * Chooses the next available filename with a numeric suffix in a directory
 * 
 * ```
 * "/ext/example_dir/example_file123.txt"
 *  \______________/ \__________/\_/\__/
 *       dirPath       fileName   |  |
 *                                |  +---- fileExt
 *                                +------- selected by this function
 * ```
 * 
 * @param dirPath The directory to look in
 * @param fileName The base of the filename (the part before the numeric suffix)
 * @param fileExt The extension of the filename (the part after the numeric suffix)
 * @param maxLen The maximum length of the filename with the numeric suffix
 * @returns The base of the filename with the next available numeric suffix,
 *          without the extension or the base directory.
 * @version Added in JS SDK 0.1
 */
export declare function nextAvailableFilename(dirPath: string, fileName: string, fileExt: string, maxLen: number): string;

// path operations that do not access the filesystem

/**
 * Determines whether the two paths are equivalent. Respects filesystem-defined
 * path equivalence rules.
 * @version Added in JS SDK 0.1
 */
export declare function arePathsEqual(path1: string, path2: string): boolean;
/**
 * Determines whether a path is a subpath of another path. Respects
 * filesystem-defined path equivalence rules.
 * @param parentPath The parent path
 * @param childPath The child path
 * @version Added in JS SDK 0.1
 */
export declare function isSubpathOf(parentPath: string, childPath: string): boolean;

// virtual mount api for mounting disk images formatted as FatFs (exFAT, FAT32, FAT16...)

/**
 * Initialize virtual mount api with disk image at given path.
 * Errors on failure.
 * @param parentPath Path to disk image file
 * @version Available with JS feature `storage-virtual`
 */
export declare function virtualInit(path: string): void;
/**
 * Mount selected disk image at /mnt path.
 * Errors on failure.
 * @version Available with JS feature `storage-virtual`
 */
export declare function virtualMount(): void;
/**
 * Deinitialize virtual mount api.
 * Errors on failure.
 * @version Available with JS feature `storage-virtual`
 */
export declare function virtualQuit(): void;
```


## Módulo math

```ts
/**
 * Math operations
 * @version Added in JS SDK 0.1
 * @module
 */

/** @version Added in JS SDK 0.1 */
export function isEqual(a: number, b: number, tolerance: number): boolean;
/** @version Added in JS SDK 0.1 */
export function abs(n: number): number;
/** @version Added in JS SDK 0.1 */
export function acos(n: number): number;
/** @version Added in JS SDK 0.1 */
export function acosh(n: number): number;
/** @version Added in JS SDK 0.1 */
export function asin(n: number): number;
/** @version Added in JS SDK 0.1 */
export function asinh(n: number): number;
/** @version Added in JS SDK 0.1 */
export function atan(n: number): number;
/** @version Added in JS SDK 0.1 */
export function atan2(a: number, b: number): number;
/** @version Added in JS SDK 0.1 */
export function atanh(n: number): number;
/** @version Added in JS SDK 0.1 */
export function cbrt(n: number): number;
/** @version Added in JS SDK 0.1 */
export function ceil(n: number): number;
/** @version Added in JS SDK 0.1 */
export function clz32(n: number): number;
/** @version Added in JS SDK 0.1 */
export function cos(n: number): number;
/** @version Added in JS SDK 0.1 */
export function exp(n: number): number;
/** @version Added in JS SDK 0.1 */
export function floor(n: number): number;
/** @version Added in JS SDK 0.1 */
export function log(n: number): number;
/** @version Added in JS SDK 0.1 */
export function max(n: number, m: number): number;
/** @version Added in JS SDK 0.1 */
export function min(n: number, m: number): number;
/** @version Added in JS SDK 0.1 */
export function pow(n: number, m: number): number;
/** @version Added in JS SDK 0.1 */
export function random(): number;
/** @version Added in JS SDK 0.1 */
export function sign(n: number): number;
/** @version Added in JS SDK 0.1 */
export function sin(n: number): number;
/** @version Added in JS SDK 0.1 */
export function sqrt(n: number): number;
/** @version Added in JS SDK 0.1 */
export function trunc(n: number): number;
/** @version Added in JS SDK 0.1 */
declare const PI: number;
/** @version Added in JS SDK 0.1 */
declare const E: number;
/** @version Added in JS SDK 0.1 */
declare const EPSILON: number;
```


## Módulo blebeacon

```ts
/**
 * Module for using the BLE extra beacon
 * @version Available with JS feature `blebeacon`
 * @module
 */

/**
 * @brief Check if the BLE beacon is active
 */
export declare function isActive(): boolean;

/**
 * @brief Set BLE beacon configuration
 * @param mac The MAC address to use
 * @param power The power level to use, in GapAdvPowerLevel scale: 0x00 (-40dBm) to 0x1F (+6dBm)
 * @param minInterval Minimum advertisement interval
 * @param maxInterval Maximum advertisement interval
 */
export declare function setConfig(mac: Uint8Array, power?: number, minInterval?: number, maxInterval?: number): void;

/**
 * @brief Set BLE beacon advertisement data
 * @param data The advertisement data to use
 */
export declare function setData(data: Uint8Array): void;

/**
 * @brief Start BLE beacon
 */
export declare function start(): void;

/**
 * @brief Stop BLE beacon
 */
export declare function stop(): void;

/**
 * @brief Set whether the BLE beacon will remain active after the script exits
 * @param keep True if BLE beacon should remain active after script exit
 */
export declare function keepAlive(keep: boolean): void;
```


## Módulo usbdisk

```ts
/**
 * Module for USB mass storage emulation
 * @version Available with JS feature `usbdisk`
 * @module
 */

/**
 * @brief Create a disk image and format it as FatFs, error on failure
 * @param path Where to create the disk image
 * @param size How big the disk image should be
 * @version Available with JS feature `usbdisk-createimage`
 */
export declare function createImage(path: string, size: number): void;

/**
 * @brief Start emulating mass storage device
 * @param path The disk image to emulate
 */
export declare function start(path: string): void;

/**
 * @brief Stop emulating mass storage device
 */
export declare function stop(): void;

/**
 * @brief Check if the mass storage device was exected
 * 
 * Useful as a loop condition with a delay, so UsbDisk keeps running until ejected
 * 
 */
export declare function wasEjected(): boolean;
```


## Módulo vgm

```ts
/**
 * Module for interactive with Flipper Video Game Module (VGM)
 * @version Available with JS feature `vgm`
 * @module
 */

/**
 * @brief Get current VGM pitch, or undefined if VGM not present
 */
export declare function getPitch(): number | undefined;

/**
 * @brief Get current VGM roll, or undefined if VGM not present
 */
export declare function getRoll(): number | undefined;

/**
 * @brief Get current VGM yaw, or undefined if VGM not present
 */
export declare function getYaw(): number | undefined;

/**
 * @brief Wait until yaw changed by specified amount
 * 
 * Returns how much the yaw changed from initial value if it exceeded the
 * specified yaw angle, or returns 0 if it was not exceeded within the timeout
 * Or returns undefined if VGM is not present
 * 
 * @param angle How much the yaw needs to change
 * @param timeout Maximum time in milliseconds to wait for specified yaw change, default 3000ms
 */
export declare function deltaYaw(angle: number, timeout?: number): number | undefined;
```


## Módulo flipper

```ts
/**
 * Module for querying device properties
 * @version Added in JS SDK 0.1
 * @module
 */

/**
 * @brief Returns the device model
 * @version Added in JS SDK 0.1
 */
export declare function getModel(): string;

/**
 * @brief Returns the name of the virtual dolphin
 * @version Added in JS SDK 0.1
 */
export declare function getName(): string;

/**
 * @brief Returns the battery charge percentage
 * @version Added in JS SDK 0.1
 */
export declare function getBatteryCharge(): number;

/**
 * @warning Do **NOT** use this to check the presence or absence of features. If
 *          you do, I'm gonna be sad :( Instead, refer to `checkSdkFeatures` and
 *          other similar mechanisms.
 * @note Momentum firmware reports `"momentum"`. / Official firmware reports `"flipperdevices"`.
 * @version Added in JS SDK 0.1
 */
export declare const firmwareVendor: string;

/**
 * @warning Do **NOT** use this to check the presence or absence of features. If
 *          you do, I'm gonna be sad :( Instead, refer to
 *          `checkSdkCompatibility` and other similar mechanisms.
 * @note You're looking at JS SDK 0.1
 * @version Added in JS SDK 0.1
 */
export declare const jsSdkVersion: [number, number];
```
