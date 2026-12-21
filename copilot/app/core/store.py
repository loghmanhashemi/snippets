from dataclasses import dataclass, field

from app.schemas.cart import CartItemResponse
from app.schemas.order import OrderResponse
from app.schemas.product import ProductResponse


@dataclass
class Store:
    products: dict[int, ProductResponse] = field(default_factory=dict)
    cart: dict[int, int] = field(default_factory=dict)
    orders: dict[int, OrderResponse] = field(default_factory=dict)
    next_product_id: int = 1
    next_order_id: int = 1


store = Store()

PRODUCT_DETAILS = {
    1: (
        "Soft over-ear cushions and balanced sound make these headphones a comfortable choice for work, travel, and everyday listening.",
        {"Connection": "Wireless Bluetooth", "Battery": "Up to 30 hours", "Weight": "240 g", "Color": "Forest black"},
    ),
    2: (
        "A sturdy ceramic mug with a comfortable handle and a warm, handcrafted feel for coffee, tea, or a quiet morning.",
        {"Capacity": "350 ml", "Material": "Glazed ceramic", "Care": "Dishwasher safe", "Color": "Warm ivory"},
    ),
    3: (
        "A reusable hardcover notebook with smooth pages, a lay-flat binding, and plenty of room for sketches, plans, and ideas.",
        {"Pages": "192", "Size": "A5", "Paper": "FSC-certified 90 gsm", "Binding": "Lay-flat hardcover"},
    ),
    4: (
        "A refined minimal watch with an easy-to-read face and a soft leather strap designed for comfortable all-day wear.",
        {"Case": "38 mm stainless steel", "Movement": "Quartz", "Strap": "Vegetable-tanned leather", "Water resistance": "3 ATM"},
    ),
    5: (
        "A compact camera for everyday adventures, with simple controls and crisp color that make it easy to capture the moment.",
        {"Sensor": "20 MP", "Lens": "24 mm f/2.8", "Video": "4K at 30 fps", "Storage": "MicroSD"},
    ),
    6: (
        "A lightweight city backpack with organized pockets, padded straps, and a clean shape that moves easily from commute to weekend.",
        {"Capacity": "18 L", "Material": "Recycled nylon", "Laptop sleeve": "Up to 14 inches", "Weight": "620 g"},
    ),
    7: (
        "A durable double-wall bottle that keeps drinks cold or warm while its slim profile fits comfortably in a bag or cup holder.",
        {"Capacity": "600 ml", "Material": "Food-grade stainless steel", "Insulation": "Double wall", "Care": "Hand wash"},
    ),
    8: (
        "A compact mechanical keyboard with tactile switches, quiet operation, and a sturdy frame for focused work or casual play.",
        {"Layout": "75%", "Switches": "Tactile low-noise", "Connection": "USB-C / Bluetooth", "Battery": "Up to 80 hours"},
    ),
    9: (
        "An adjustable desk lamp with a warm, focused beam, compact footprint, and simple controls for reading or creative work.",
        {"Light": "Warm white LED", "Brightness": "Three levels", "Power": "USB-C", "Adjustability": "180-degree arm"},
    ),
    10: (
        "A cheerful compact plant that adds fresh color to a desk or shelf and comes in an easy-care ceramic planter.",
        {"Plant": "Pothos", "Pot size": "12 cm", "Light": "Indirect light", "Care": "Water every 7-10 days"},
    ),
    11: (
        "Lightweight classic sunglasses with comfortable nose pads and protective lenses for sunny city walks and weekend trips.",
        {"Lens": "UV400 polarized", "Frame": "Recycled acetate", "Fit": "Medium", "Includes": "Protective case"},
    ),
    12: (
        "A portable speaker with a rich balanced sound, simple controls, and enough battery for a full day of music.",
        {"Output": "20 W", "Battery": "Up to 18 hours", "Connection": "Bluetooth 5.3", "Protection": "IPX5 splash resistant"},
    ),
    13: (
        "A roomy canvas tote with reinforced handles and durable stitching for groceries, books, work essentials, and everyday errands.",
        {"Material": "Organic cotton canvas", "Dimensions": "40 x 38 x 12 cm", "Handles": "Reinforced 28 cm", "Care": "Machine wash cold"},
    ),
}


def reset_store() -> None:
    """Reset demo data for a clean application or test state."""
    store.products.clear()
    store.cart.clear()
    store.orders.clear()
    store.next_product_id = 14
    store.next_order_id = 1
    store.products.update(
        {
            1: ProductResponse(
                id=1,
                name="Wireless Headphones",
                description="Comfortable everyday headphones",
                price=79.99,
                stock=12,
                long_description=PRODUCT_DETAILS[1][0],
                specifications=PRODUCT_DETAILS[1][1],
            ),
            2: ProductResponse(
                id=2,
                name="Coffee Mug",
                description="A ceramic mug for your morning coffee",
                price=19.99,
                stock=25,
                long_description=PRODUCT_DETAILS[2][0],
                specifications=PRODUCT_DETAILS[2][1],
            ),
            3: ProductResponse(
                id=3,
                name="Notebook",
                description="A reusable hardcover notebook",
                price=14.5,
                stock=30,
                long_description=PRODUCT_DETAILS[3][0],
                specifications=PRODUCT_DETAILS[3][1],
            ),
            4: ProductResponse(
                id=4,
                name="Minimal Watch",
                description="A clean everyday watch with a soft leather strap",
                price=49.99,
                stock=18,
                long_description=PRODUCT_DETAILS[4][0],
                specifications=PRODUCT_DETAILS[4][1],
            ),
            5: ProductResponse(
                id=5,
                name="Pocket Camera",
                description="A compact camera for spontaneous adventures",
                price=129.99,
                stock=8,
                long_description=PRODUCT_DETAILS[5][0],
                specifications=PRODUCT_DETAILS[5][1],
            ),
            6: ProductResponse(
                id=6,
                name="City Backpack",
                description="A lightweight daypack with room for everything",
                price=64.5,
                stock=16,
                long_description=PRODUCT_DETAILS[6][0],
                specifications=PRODUCT_DETAILS[6][1],
            ),
            7: ProductResponse(
                id=7,
                name="Steel Bottle",
                description="An insulated bottle that keeps drinks just right",
                price=24.99,
                stock=40,
                long_description=PRODUCT_DETAILS[7][0],
                specifications=PRODUCT_DETAILS[7][1],
            ),
            8: ProductResponse(
                id=8,
                name="Mechanical Keyboard",
                description="A compact keyboard with tactile keys",
                price=89.99,
                stock=10,
                long_description=PRODUCT_DETAILS[8][0],
                specifications=PRODUCT_DETAILS[8][1],
            ),
            9: ProductResponse(
                id=9,
                name="Desk Lamp",
                description="A warm adjustable lamp for focused work",
                price=39.99,
                stock=14,
                long_description=PRODUCT_DETAILS[9][0],
                specifications=PRODUCT_DETAILS[9][1],
            ),
            10: ProductResponse(
                id=10,
                name="Desk Plant",
                description="A cheerful little plant for a brighter desk",
                price=22.5,
                stock=22,
                long_description=PRODUCT_DETAILS[10][0],
                specifications=PRODUCT_DETAILS[10][1],
            ),
            11: ProductResponse(
                id=11,
                name="Classic Sunglasses",
                description="Timeless shades with lightweight frames",
                price=34.99,
                stock=20,
                long_description=PRODUCT_DETAILS[11][0],
                specifications=PRODUCT_DETAILS[11][1],
            ),
            12: ProductResponse(
                id=12,
                name="Portable Speaker",
                description="A small speaker with warm, clear sound",
                price=54.99,
                stock=11,
                long_description=PRODUCT_DETAILS[12][0],
                specifications=PRODUCT_DETAILS[12][1],
            ),
            13: ProductResponse(
                id=13,
                name="Canvas Tote",
                description="A sturdy everyday tote made for daily errands",
                price=18.99,
                stock=28,
                long_description=PRODUCT_DETAILS[13][0],
                specifications=PRODUCT_DETAILS[13][1],
            ),
        }
    )


def cart_items() -> list[CartItemResponse]:
    """Build cart item responses from the current store."""
    items: list[CartItemResponse] = []
    for product_id, quantity in store.cart.items():
        product = store.products.get(product_id)
        if product is None:
            continue
        items.append(
            CartItemResponse(
                product_id=product.id,
                name=product.name,
                quantity=quantity,
                unit_price=product.price,
                subtotal=round(product.price * quantity, 2),
            )
        )
    return items


reset_store()
